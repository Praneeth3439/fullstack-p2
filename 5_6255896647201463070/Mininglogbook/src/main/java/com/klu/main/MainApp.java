package com.klu.main;

import com.klu.dao.MineSiteDAO;
import com.klu.entity.MineSite;

public class MainApp {
    public static void main(String[] args) {
        MineSiteDAO mineSiteDAO = new MineSiteDAO();
        
        // Insert first mine
        MineSite mine1 = new MineSite();
        mine1.setName("Alpha Mine");
        mine1.setLocation("Odisha");
        mine1.setStatus("ACTIVE");
        mineSiteDAO.save(mine1);
        
        // Insert second mine
        MineSite mine2 = new MineSite();
        mine2.setName("Beta Mine");
        mine2.setLocation("Tamil Nadu");
        mine2.setStatus("ACTIVE");
        mineSiteDAO.save(mine2);
        
        // Insert third mine
        MineSite mine3 = new MineSite();
        mine3.setName("Gamma Mine");
        mine3.setLocation("Kerala");
        mine3.setStatus("ACTIVE");
        mineSiteDAO.save(mine3);

        System.out.println("Multiple mine records inserted successfully");
    }
}