package com.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.sBeans.ShopingCart;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FileSystemXmlApplicationContext ctx=new FileSystemXmlApplicationContext("src/com/confgs/applicationContext.xml");
		ShopingCart sc=ctx.getBean("shopcart",ShopingCart.class);
		sc.checkout(1200.0);
		ctx.close();
	}

}
