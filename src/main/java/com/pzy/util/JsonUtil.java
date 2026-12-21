package com.pzy.util;

import com.alibaba.fastjson.JSONObject;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * JSON 响应工具：所有接口统一返回 {"code":1,"msg":"..."} 的格式
 * code = 1 表示成功，code = 0 表示失败
 */
public class JsonUtil {

    /** 成功响应 */
    public static String ok(String msg) {
        JSONObject obj = new JSONObject();
        obj.put("code", 1);
        obj.put("msg", msg);
        return obj.toJSONString();
    }

    /** 失败响应 */
    public static String fail(String msg) {
        JSONObject obj = new JSONObject();
        obj.put("code", 0);
        obj.put("msg", msg);
        return obj.toJSONString();
    }

    /** 把 JSON 字符串写回浏览器 */
    public static void write(HttpServletResponse response, String json) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(json);
    }
}
