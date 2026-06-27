package com.tka.repository;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.entity.Player;

@Repository
public class PlayerRepository {

	@Autowired
	private SessionFactory factory ;
	
	public Player addPlayer(Player player) {
		Session session=null;
		try {
			session=factory.openSession();
			Transaction tr=session.beginTransaction();
			session.save(player);
			tr.commit();
			return player;
		} catch (Exception e) {
			 e.printStackTrace();
		}
		finally {
			if(session!=null) session.close();
		}
		return null;
	}

	public List<Player> addAllPlayer(List<Player> players) {
		 Session session=null;
		 
		 try {
			session=factory.openSession();
			Transaction tr=session.beginTransaction();
			for (Player player : players) {
				session.save(player);
			}
			tr.commit();
			return players;
		}
		 catch (Exception e) {
			e.printStackTrace();
		}
		 finally {
			if(session!=null) session.close();
		}
		 return null;
	}
	
	public List<Player> getAllPlayers(){
		Session session=null;
		
		try {
			session=factory.openSession();
			Transaction tr=session.beginTransaction();
			Criteria cr=session.createCriteria(Player.class);
			List<Player> players= cr.list();
			tr.commit();
			return players;
		} 
		catch (Exception e) {
			 e.printStackTrace();
		}finally {
			if(session!=null) session.close();
		}
		return null;
	}

	public void deletePlayer(int id) {
		 Session session=null;
		 try {
			session=factory.openSession();
			Transaction tr=session.beginTransaction();	
			Player player=session.get(Player.class,  id);
			session.delete(player);
			tr.commit();
		} 
		 catch (Exception e) {
			 e.printStackTrace();
		}finally {
			if(session!=null) session.close();
		}
	}

	public List<Player> getPlayerByName(String name) {
		 Session session=null;
		 try {
			session=factory.openSession();
			 String hql="from Player where name = :nm";
			 List<Player> player= session.createQuery(hql,Player.class).
			 setParameter("nm", name).
			 list();
			 return player;
		}
		 catch (Exception e) {
			 e.printStackTrace();
		}finally {
			if(session !=null) session.close();
		}
		return null;
	}

	public List<Player> getPlayersByLocation(String location) {
		Session session =null;
		try {
			session=factory.openSession();
			String hql="from Player where location = :loc";
			List<Player> players= session.createQuery(hql,Player.class).
			setParameter("loc",location).
			list();
			return players;
		}
		catch (Exception e) {
			 e.printStackTrace();
		}
		finally {
			if(session !=null) session.close();
		}
		 return null;
	}

	public List<Player> getPlayerByRuns(int runs) {
		 Session session=null;
		 
		 try {
			session=factory.openSession();
			Criteria cr=session.createCriteria(Player.class);
			cr.add(Restrictions.gt("runs",runs));
			return cr.list();
		} 
		 catch (Exception e) {
			e.printStackTrace();
		}
		 finally {
			 if(session!=null) session.close();
		 }
		return null;
	}

	public Player updatePlayer(Player player) {
		 Session session=null;
		 
		 try {
			int id=player.getId();
			session=factory.openSession();
			Player exPlayer= session.get(Player.class,  id);
			exPlayer.setName(player.getName());
			exPlayer.setJerseyNo(player.getJerseyNo());
			exPlayer.setLocation(player.getLocation());
			exPlayer.setRuns(player.getRuns());
			session.saveOrUpdate(exPlayer);
			return exPlayer;
		} 
		 catch (Exception e) {
			 e.printStackTrace();
		}
		 finally {
			 if(session!=null) session.close();
		 }
		return null;
	}

	public List<Player> getPlayerByJerseyNo(int jerseyNo) {
		 Session session=null;
		 
		 try {
			session=factory.openSession();
			String hql="from Player where jerseyNo = :jNo";
			List<Player> player=  session.createQuery(hql,Player.class).
			setParameter("jNo",jerseyNo).list()
			;
			return player;
		} catch (Exception e) {
			 e.printStackTrace();
		}
		 finally {
			 if(session!=null) session.close();
		 }
		return null;
	}

	public Player updateLocation(int id,String location) {
		
		Session session=null;
		
		try {
			session=factory.openSession();
			Transaction tr=session.beginTransaction();
			Player ExPlayer= session.get(Player.class, id);
			ExPlayer.setLocation(location);
			session.saveOrUpdate(ExPlayer);
			return ExPlayer;
		} catch (Exception e) {
			 e.printStackTrace();
		}
		finally {
			if(session!=null) session.close();
		}
		return null;
	}

	public void deletePlayerByLocation(String location) {
		 Session session=null;
		 
		 try {
			session=factory.openSession();
			Transaction tr=session.beginTransaction();
			
			String hql="delete from Player where location = :loc ";
			 session.createQuery(hql).
			setParameter("loc", location).executeUpdate();
			tr.commit();
		} 
		 catch (Exception e) {
			 e.printStackTrace();
		} 
		 finally {
			 if(session!=null) session.close();
		 }
	}

	public void increaseRuns(int runs) {
		 Session session=null;
		 
		 try {
			session=factory.openSession();
			Transaction tr=session.beginTransaction();
			String hql="update Player set runs=runs+ :runs";
			session.createQuery(hql)
			.setParameter("runs", runs).
			executeUpdate();
			tr.commit();
		} 
		 catch (Exception e) {
			 e.printStackTrace();
		}finally {
			if(session !=null) session.close();
		}
	}
}
