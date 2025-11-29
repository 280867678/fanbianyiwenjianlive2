package com.gen.mh.webapps.unity;

import com.alipay.sdk.packet.e;
import com.alipay.sdk.util.l;
import com.amazonaws.services.s3.internal.Constants;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.seven.movie.commonsdk.core.EventBusHub.RED;
import com.seven.movie.hotfix.tk.shareutil.ShareConstants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import org.seamless.xhtml.XHTML.ATTR;

public class UnityPlugin extends Plugin {
    public static int id = 1638;
    public static Stack stack = new Stack();
    public Map<String, Class<Unity>> unityClasses = new HashMap();
    Map<String, Map<String, Field>> unityFields = new HashMap();
    Map<String, Map<String, Method>> unityMethods = new HashMap();
    public Map<String, Object> unityObjectMap = new HashMap();
    public Map<String, Object> unityObjectWithJava = new HashMap();

    public UnityPlugin() {
        super("unity");
        stack.push(this.unityObjectMap);
    }

    public <T extends Unity> void registerUnity(Class<T> cls, String str) {
        String str2 = "@";
        if (!str.startsWith(str2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(str);
            str = stringBuilder.toString();
        }
        this.unityClasses.put(str, cls);
    }

    public void registerObject(Unity unity, String str) {
        registerObject(unity, str, null);
    }

    public void registerObject(Unity unity, String str, Object obj) {
        String str2 = "@";
        try {
            if (!str.startsWith(str2)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(str);
                str = stringBuilder.toString();
            }
            unity.setWebViewFragment(getWebViewFragment());
            unity.setExecutor(getExecutor());
            unity.onInitialize(obj);
            unity.setId(str);
            this.unityObjectWithJava.put(str, unity);
            unity.onReady();
        } catch (Unity unity2) {
            unity2.printStackTrace();
        }
    }

    public void process(String str, PluginCallback pluginCallback) {
        Logger.i("UnityPlugin", str);
        Map map = (Map) new Gson().fromJson(str, Map.class);
        if (map != null) {
            String str2 = (String) map.get("action");
            int i = -1;
            switch (str2.hashCode()) {
                case -1183693704:
                    if (str2.equals("invoke")) {
                        i = 1;
                        break;
                    }
                    break;
                case 108960:
                    if (str2.equals(ShareConstants.NEW_VERSION)) {
                        i = 2;
                        break;
                    }
                    break;
                case 3143097:
                    if (str2.equals(RED.FIND)) {
                        i = 0;
                        break;
                    }
                    break;
                case 539043005:
                    if (str2.equals("push.state")) {
                        i = 4;
                        break;
                    }
                    break;
                case 1557372922:
                    if (str2.equals("destroy")) {
                        i = 3;
                        break;
                    }
                    break;
                case 1649844916:
                    if (str2.equals("pop.state")) {
                        i = 5;
                        break;
                    }
                    break;
                default:
                    break;
            }
            if (i == 0) {
                findAction((String) map.get("key"), pluginCallback);
            } else if (i == 1) {
                invokeAction(map, pluginCallback);
            } else if (i == 2) {
                newAction(map, pluginCallback);
            } else if (i == 3) {
                destroyAction(map, pluginCallback);
            } else if (i == 4) {
                pushStateAction();
            } else if (i == 5) {
                popStateAction();
            }
        }
    }

    private void findAction(String str, PluginCallback pluginCallback) {
        boolean containsKey = this.unityClasses.containsKey(str);
        int i = 0;
        Boolean valueOf = Boolean.valueOf(false);
        String str2 = "methods";
        String str3 = "key";
        String str4 = "type";
        Boolean valueOf2 = Boolean.valueOf(true);
        String str5 = "success";
        if (containsKey) {
            Map hashMap = new HashMap();
            hashMap.put(str4, ATTR.CLASS);
            hashMap.put(str3, str);
            Class cls = (Class) this.unityClasses.get(str);
            List arrayList = new ArrayList();
            if (cls != null) {
                Method[] methods = cls.getMethods();
                int length = methods.length;
                while (i < length) {
                    Method method = methods[i];
                    if (Modifier.isStatic(method.getModifiers())) {
                        arrayList.add(method.getName());
                    }
                    i++;
                }
            }
            hashMap.put(str5, valueOf2);
            hashMap.put(str2, arrayList);
            pluginCallback.response(hashMap);
        }
        containsKey = this.unityObjectWithJava.containsKey(str);
        String str6 = e.q;
        String str7 = "object";
        if (containsKey) {
            hashMap = new HashMap();
            hashMap.put(str4, str7);
            hashMap.put(str3, str);
            Object obj = this.unityObjectWithJava.get(str);
            if (obj == null) {
                hashMap.put(str5, valueOf);
                pluginCallback.response(hashMap);
                return;
            } else if (obj instanceof Function) {
                hashMap.put(str4, str6);
                hashMap.put(str5, valueOf2);
                pluginCallback.response(hashMap);
                return;
            } else if (obj instanceof Unity) {
                hashMap.put(str2, ((Unity) obj).getMethods());
                hashMap.put(str5, valueOf2);
                pluginCallback.response(hashMap);
                return;
            }
        }
        if (this.unityObjectMap.containsKey(str)) {
            hashMap = new HashMap();
            hashMap.put(str4, str7);
            hashMap.put(str3, str);
            str = this.unityObjectMap.get(str);
            if (str == null) {
                hashMap.put(str5, valueOf);
                pluginCallback.response(hashMap);
            } else if (str instanceof Function) {
                hashMap.put(str4, str6);
                hashMap.put(str5, valueOf2);
                pluginCallback.response(hashMap);
            } else if (str instanceof Unity) {
                hashMap.put(str2, ((Unity) str).getMethods());
                hashMap.put(str5, valueOf2);
                pluginCallback.response(hashMap);
            }
        }
    }

    private void invokeAction(Map map, final PluginCallback pluginCallback) {
        String str = "key";
        if (map.get(str) != null && map.get(str).toString().length() > 0) {
            str = map.get(str).toString();
            boolean containsKey = this.unityObjectMap.containsKey(str);
            String str2 = "invoke";
            String str3 = "params";
            String str4 = e.q;
            Unity unity;
            String str5;
            if (containsKey) {
                unity = (Unity) this.unityObjectMap.get(str);
                if (unity != null) {
                    str5 = (String) map.get(str4);
                    if (map.get(str4) == null && (unity instanceof Function)) {
                        str5 = str2;
                    }
                    unity.invokeAction(str5, new MethodCallback() {
                        public void run(Object obj) {
                            Map hashMap = new HashMap();
                            hashMap.put("success", Boolean.valueOf(true));
                            hashMap.put(l.c, UnityPlugin.this.toScript(obj));
                            pluginCallback.response(hashMap);
                        }
                    }, new Object[]{fromScript(map.get(str3))});
                }
            } else if (this.unityClasses.containsKey(str)) {
                str5 = (String) map.get(str4);
                List list = (List) map.get(str3);
                Class cls = (Class) this.unityClasses.get(str);
                if (cls != null) {
                    for (Method method : cls.getMethods()) {
                        if (Modifier.isStatic(method.getModifiers()) && method.getName().equals(str5)) {
                            try {
                                method.invoke(null, new Object[]{fromScript(list), new MethodCallback() {
                                    public void run(Object obj) {
                                        Map hashMap = new HashMap();
                                        hashMap.put("success", Boolean.valueOf(true));
                                        hashMap.put(l.c, UnityPlugin.this.toScript(obj));
                                        pluginCallback.response(hashMap);
                                    }
                                }});
                            } catch (Exception e) {
                                e.printStackTrace();
                                HashMap hashMap = new HashMap();
                                hashMap.put("success", Boolean.valueOf(false));
                                hashMap.put("msg", "View not found!");
                                pluginCallback.response(hashMap);
                            }
                        }
                    }
                    return;
                }
                targetIsNull(pluginCallback);
            } else if (this.unityObjectWithJava.containsKey(str)) {
                unity = (Unity) this.unityObjectWithJava.get(str);
                if (unity != null) {
                    str5 = (String) map.get(str4);
                    if (map.get(str4) == null && (unity instanceof Function)) {
                        str5 = str2;
                    }
                    unity.invokeAction(str5, new MethodCallback() {
                        public void run(Object obj) {
                            Map hashMap = new HashMap();
                            hashMap.put("success", Boolean.valueOf(true));
                            hashMap.put(l.c, UnityPlugin.this.toScript(obj));
                            pluginCallback.response(hashMap);
                        }
                    }, new Object[]{fromScript(map.get(str3))});
                }
            } else {
                noFind(pluginCallback);
            }
        }
    }

    public Object fromScript(Object obj) {
        Logger.i("fromScript", obj != null ? obj.toString() : Constants.NULL_VERSION_ID);
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            for (int i = 0; i < list.size(); i++) {
                list.set(i, fromScript(list.get(i)));
            }
        } else if (obj instanceof Map) {
            obj = (Map) obj;
            String str = "__object";
            if (obj.get(str) == null || !((Boolean) obj.get(str)).booleanValue()) {
                for (Object next : obj.keySet()) {
                    obj.put(next, fromScript(obj.get(next)));
                }
            } else {
                String str2 = "_key";
                obj = this.unityObjectMap.containsKey(obj.get(str2).toString()) ? this.unityObjectMap.get(obj.get(str2).toString()) : null;
                if (obj == null) {
                    return null;
                }
                if (obj instanceof Function) {
                    obj = (Function) obj;
                }
                return obj;
            }
        }
        return obj;
    }

    public Object toScript(Object obj) {
        Logger.i("toScript", obj != null ? obj.toString() : Constants.NULL_VERSION_ID);
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            for (int i = 0; i < list.size(); i++) {
                list.set(i, toScript(list.get(i)));
            }
            return list;
        }
        String str = "methods";
        String str2 = "key";
        String str3 = "type";
        String str4 = "__object";
        Map hashMap;
        if (obj instanceof Unity) {
            Unity unity = (Unity) obj;
            if (!this.unityObjectMap.containsKey(unity.getId())) {
                this.unityObjectMap.put(unity.getId(), unity);
            }
            hashMap = new HashMap();
            hashMap.put(str4, Boolean.valueOf(true));
            hashMap.put(str3, "object");
            hashMap.put(str2, unity.getId());
            hashMap.put(str, unity.getMethods());
            return hashMap;
        } else if (obj instanceof Map) {
            Map map = (Map) obj;
            for (Object next : map.keySet()) {
                map.put(next, toScript(map.get(next)));
            }
            return map;
        } else if (Unity.Method.class.isAssignableFrom(obj.getClass())) {
            Unity methodFunction = new MethodFunction((Unity.Method) obj);
            obj = new HashMap();
            obj.put(str4, Boolean.valueOf(true));
            obj.put(str3, e.q);
            obj.put(str2, methodFunction.getId());
            obj.put(str, methodFunction.getMethods());
            Map map2 = this.unityObjectMap;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(methodFunction.getId());
            stringBuilder.append("");
            map2.put(stringBuilder.toString(), methodFunction);
            return obj;
        } else {
            if (obj instanceof Class) {
                Class cls = (Class) obj;
                if (Unity.class.isAssignableFrom(cls)) {
                    obj = new StringBuilder();
                    String str5 = "@";
                    obj.append(str5);
                    obj.append(cls.getName());
                    obj = obj.toString();
                    boolean containsKey = this.unityClasses.containsKey(obj);
                    String str6 = ATTR.CLASS;
                    if (containsKey) {
                        hashMap = new HashMap();
                        hashMap.put(str4, Boolean.valueOf(true));
                        hashMap.put(str3, str6);
                        hashMap.put(str2, obj);
                        hashMap.put(str, ((Class) this.unityClasses.get(obj)).getMethods());
                        return hashMap;
                    }
                    obj = this.unityClasses;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str5);
                    stringBuilder2.append(cls.getName());
                    obj.put(stringBuilder2.toString(), cls);
                    obj = new HashMap();
                    obj.put(str4, Boolean.valueOf(true));
                    obj.put(str3, str6);
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(str5);
                    stringBuilder3.append(cls.getName());
                    obj.put(str2, stringBuilder3.toString());
                    obj.put(str, cls.getMethods());
                }
            }
            return obj;
        }
    }

    private void newAction(Map map, PluginCallback pluginCallback) {
        String str = "";
        List list = (List) map.get("params");
        String str2 = "key";
        if (map.get(str2) == null || map.get(str2).toString().length() <= 0) {
            noFind(pluginCallback);
            return;
        }
        map = map.get(str2).toString();
        if (this.unityClasses.containsKey(map)) {
            Class cls = (Class) this.unityClasses.get(map);
            if (cls != null) {
                try {
                    Unity unity = (Unity) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
                    unity.setWebViewFragment(getWebViewFragment());
                    unity.setExecutor(getExecutor());
                    unity.onInitialize(fromScript(list));
                    Map map2 = this.unityObjectMap;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(unity.getId());
                    stringBuilder.append(str);
                    map2.put(stringBuilder.toString(), unity);
                    unity.onReady();
                    map2 = new HashMap();
                    map2.put("success", Boolean.valueOf(true));
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(unity.getId());
                    stringBuilder.append(str);
                    map2.put(str2, stringBuilder.toString());
                    map2.put("methods", unity.getMethods());
                    pluginCallback.response(map2);
                    return;
                } catch (Map map3) {
                    map3.printStackTrace();
                    return;
                }
            }
            targetIsNull(pluginCallback);
            return;
        }
        noFind(pluginCallback);
    }

    public void onShow() {
        super.onShow();
        for (String str : this.unityObjectWithJava.keySet()) {
            if (this.unityObjectWithJava.get(str) instanceof Unity) {
                ((Unity) this.unityObjectWithJava.get(str)).onShow();
            }
        }
        for (String str2 : this.unityObjectMap.keySet()) {
            if (this.unityObjectMap.get(str2) instanceof Unity) {
                ((Unity) this.unityObjectMap.get(str2)).onShow();
            }
        }
    }

    public void onHide() {
        super.onHide();
        for (String str : this.unityObjectWithJava.keySet()) {
            if (this.unityObjectWithJava.get(str) instanceof Unity) {
                ((Unity) this.unityObjectWithJava.get(str)).onHide();
            }
        }
        for (String str2 : this.unityObjectMap.keySet()) {
            if (this.unityObjectMap.get(str2) instanceof Unity) {
                ((Unity) this.unityObjectMap.get(str2)).onHide();
            }
        }
    }

    public void unload() {
        for (String str : this.unityObjectWithJava.keySet()) {
            if (this.unityObjectWithJava.get(str) instanceof Unity) {
                ((Unity) this.unityObjectWithJava.get(str)).unload();
                ((Unity) this.unityObjectWithJava.get(str)).onDestroy();
            }
        }
        this.unityObjectWithJava.clear();
        for (String str2 : this.unityObjectMap.keySet()) {
            if (this.unityObjectMap.get(str2) instanceof Unity) {
                ((Unity) this.unityObjectMap.get(str2)).unload();
                ((Unity) this.unityObjectMap.get(str2)).onDestroy();
            }
        }
        this.unityObjectMap.clear();
        super.unload();
    }

    private void destroyAction(Map map, PluginCallback pluginCallback) {
        String str = "key";
        if (this.unityObjectMap.containsKey(map.get(str))) {
            Unity unity = (Unity) this.unityObjectMap.get(map.get(str));
            if (unity != null) {
                unity.unload();
                unity.onDestroy();
                this.unityObjectMap.remove(unity);
                Map hashMap = new HashMap();
                hashMap.put("success", Boolean.valueOf(true));
                hashMap.put(str, map.get(str));
                pluginCallback.response(hashMap);
                return;
            }
            targetIsNull(pluginCallback);
            return;
        }
        noFind(pluginCallback);
    }

    private void pushStateAction() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("sss size:");
        stringBuilder.append(stack.size());
        Logger.i(stringBuilder.toString());
        this.unityObjectMap = new HashMap();
        stack.push(this.unityObjectMap);
    }

    private void popStateAction() {
        if (stack.size() > 0) {
            stack.pop();
        }
    }

    private void targetIsNull(PluginCallback pluginCallback) {
        String str = "The find target is null";
        Logger.w("Unity", str);
        HashMap hashMap = new HashMap();
        hashMap.put("success", Boolean.valueOf(false));
        hashMap.put("msg", str);
        pluginCallback.response(hashMap);
    }

    private void noFind(PluginCallback pluginCallback) {
        String str = "No key find";
        Logger.w("Unity", str);
        HashMap hashMap = new HashMap();
        hashMap.put("success", Boolean.valueOf(false));
        hashMap.put("msg", str);
        pluginCallback.response(hashMap);
    }
}
