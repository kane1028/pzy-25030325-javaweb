package com.pzy.util;

import java.security.MessageDigest;

/**
 * MD5 加密工具：把明文密码转成 32 位十六进制字符串再存库
 */
public class MD5Util {

    public static String md5(String text) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] bytes = md.digest(text.getBytes("UTF-8"));
            String hex = "";
            for (int i = 0; i < bytes.length; i++) {
                String s = Integer.toHexString(bytes[i] & 0xff);
                if (s.length() == 1) {
                    s = "0" + s; // 不足两位前面补 0
                }
                hex = hex + s;
            }
            return hex;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
