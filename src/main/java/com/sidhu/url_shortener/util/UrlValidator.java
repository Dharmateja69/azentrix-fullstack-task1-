package com.sidhu.url_shortener.util;

import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;

public class UrlValidator {

    public static boolean isValidUrl(String url) {

        try {

            URI uri = new URI(url);

            return uri.getScheme() != null
                    && (uri.getScheme().equals("http")
                    || uri.getScheme().equals("https"))
                    && uri.getHost() != null;

        } catch (Exception e) {

            return false;

        }
    }
    
    public static boolean isOwnDomain(String url, String appDomain) {

        try {

            URI uri = new URI(url);

            return uri.getHost() != null
                    && uri.getHost().equalsIgnoreCase(appDomain);

        } catch (Exception e) {

            return true;

        }
    }
        
    public static boolean isDomainResolvable(String url) {

        try {

            URI uri = new URI(url);

            String host = uri.getHost();

            if (host == null || host.isEmpty()) {
                return false;
            }

           InetAddress address =  InetAddress.getByName(host);
            System.out.println(address+" ");
            return true;

        } catch (Exception e) {

            return false;

        }
    }
	/*
	 * public static boolean isReachable(String url) {
	 * 
	 * try {
	 * 
	 * System.out.println("Checking reachability for : " + url);
	 * 
	 * // First try HEAD request HttpURLConnection connection = (HttpURLConnection)
	 * new URL(url).openConnection();
	 * 
	 * connection.setInstanceFollowRedirects(true);
	 * connection.setRequestMethod("HEAD"); connection.setConnectTimeout(5000);
	 * connection.setReadTimeout(5000);
	 * 
	 * int headStatus = connection.getResponseCode();
	 * 
	 * System.out.println("HEAD Response Code : " + headStatus);
	 * 
	 * if (headStatus >= 200 && headStatus < 400) {
	 * 
	 * System.out.println("HEAD request successful"); return true;
	 * 
	 * }
	 * 
	 * // If HEAD fails, try GET
	 * System.out.println("HEAD failed. Trying GET request...");
	 * 
	 * connection.disconnect();
	 * 
	 * connection = (HttpURLConnection) new URL(url).openConnection();
	 * 
	 * connection.setInstanceFollowRedirects(true);
	 * connection.setRequestMethod("GET"); connection.setConnectTimeout(5000);
	 * connection.setReadTimeout(5000);
	 * 
	 * int getStatus = connection.getResponseCode();
	 * 
	 * System.out.println("GET Response Code : " + getStatus);
	 * 
	 * if (getStatus >= 200 && getStatus < 400) {
	 * 
	 * System.out.println("GET request successful"); return true;
	 * 
	 * }
	 * 
	 * System.out.println("URL is not reachable"); return false;
	 * 
	 * } catch (Exception e) {
	 * 
	 * System.out.println("Exception while checking reachability");
	 * e.printStackTrace();
	 * 
	 * return false; } }
	 */
    
    }