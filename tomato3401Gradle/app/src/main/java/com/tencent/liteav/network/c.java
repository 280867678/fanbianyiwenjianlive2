package com.tencent.liteav.network;

import com.one.tomato.entity.Ad;
import com.tencent.liteav.basic.f.b;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TXCIntelligentRoute.java */
/* loaded from: classes3.dex */
class c {
    private final String c = "http://tcdns.myqcloud.com/queryip";
    private final String d = "forward_stream";
    private final String e = "forward_num";
    private final String f = "request_type";
    private final String g = "sdk_version";
    private final String h = "51451748-d8f2-4629-9071-db2983aa7251";

    /* renamed from: a  reason: collision with root package name */
    public b f1332a = null;

    /* renamed from: b  reason: collision with root package name */
    public int f1333b = 5;
    private Thread i = null;

    public void a(final String str, final int i) {
        this.i = new Thread("TXCPushRoute") { // from class: com.tencent.liteav.network.c.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                if (c.this.f1332a != null) {
                    ArrayList<a> arrayList = new ArrayList<>();
                    for (int i2 = 0; i2 < 5; i2++) {
                        try {
                            String b2 = c.this.b(str, i);
                            try {
                                JSONObject jSONObject = new JSONObject(b2);
                                if (jSONObject.has("use") && jSONObject.getInt("use") == 0) {
                                    break;
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            arrayList = c.this.a(b2);
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        if (arrayList != null && arrayList.size() > 0) {
                            break;
                        }
                        Thread.sleep(1000L, 0);
                    }
                    c.this.f1332a.onFetchDone(0, arrayList);
                }
            }
        };
        this.i.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str, int i) {
        InputStream c;
        StringBuffer stringBuffer = new StringBuffer("");
        try {
            c = c(str, i);
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (c == null) {
            return "";
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(c));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            stringBuffer.append(readLine);
        }
        return stringBuffer.toString();
    }

    private InputStream c(String str, int i) throws IOException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("http://tcdns.myqcloud.com/queryip").openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setRequestProperty("forward_stream", str);
            httpURLConnection.setRequestProperty("forward_num", "2");
            httpURLConnection.setRequestProperty("sdk_version", TXCCommonUtil.getSDKVersionStr());
            if (i == 1) {
                httpURLConnection.setRequestProperty("request_type", "1");
            } else if (i == 2) {
                httpURLConnection.setRequestProperty("request_type", "2");
            } else {
                httpURLConnection.setRequestProperty("request_type", "3");
            }
            if (this.f1333b > 0) {
                httpURLConnection.setConnectTimeout(this.f1333b * 1000);
                httpURLConnection.setReadTimeout(this.f1333b * 1000);
            }
            httpURLConnection.connect();
            if (httpURLConnection.getResponseCode() == 200) {
                return httpURLConnection.getInputStream();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<a> a(String str) {
        JSONArray jSONArray;
        ArrayList<a> arrayList = new ArrayList<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.getInt("state") != 0 || (jSONArray = jSONObject.getJSONObject("content").getJSONArray(Ad.TYPE_LIST)) == null) {
                return null;
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                a a2 = a((JSONObject) jSONArray.opt(i));
                if (a2 != null && a2.c) {
                    arrayList.add(a2);
                }
            }
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                a a3 = a((JSONObject) jSONArray.opt(i2));
                if (a3 != null && !a3.c) {
                    arrayList.add(a3);
                }
            }
            if (b.a().a("Network", "EnableRouteOptimize") != 1 || !m.a().c()) {
                long a4 = b.a().a("Network", "RouteSamplingMaxCount");
                if (a4 >= 1) {
                    long a5 = m.a().a("51451748-d8f2-4629-9071-db2983aa7251");
                    if (a5 <= a4) {
                        arrayList = a(arrayList, false);
                        m.a().a("51451748-d8f2-4629-9071-db2983aa7251", a5 + 1);
                    }
                }
                a(arrayList);
                return arrayList;
            }
            ArrayList<a> a6 = a(arrayList, true);
            a(a6);
            return a6;
        } catch (JSONException e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    private a a(JSONObject jSONObject) {
        a aVar = new a();
        try {
            aVar.f1319a = jSONObject.getString("ip");
            aVar.f1320b = jSONObject.getString("port");
            aVar.e = 0;
            aVar.c = false;
            aVar.d = b(aVar.f1319a);
            if (jSONObject.has("type") && jSONObject.getInt("type") == 2) {
                aVar.c = true;
            }
            return aVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private boolean b(String str) {
        if (str != null) {
            for (String str2 : str.split("[.]")) {
                if (!c(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean c(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ArrayList<a> a(ArrayList<a> arrayList, boolean z) {
        a aVar;
        a aVar2;
        a aVar3 = null;
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<a> it2 = arrayList.iterator();
        loop0: while (true) {
            aVar = aVar3;
            while (it2.hasNext()) {
                aVar3 = it2.next();
                if (aVar3.c) {
                    arrayList2.add(aVar3);
                } else if (aVar3.d) {
                    break;
                } else {
                    arrayList3.add(aVar3);
                }
            }
        }
        ArrayList<a> arrayList4 = new ArrayList<>();
        while (true) {
            if (arrayList2.size() <= 0 && arrayList3.size() <= 0) {
                break;
            }
            if (z) {
                if (aVar != null) {
                    arrayList4.add(aVar);
                }
                if (arrayList2.size() > 0) {
                    arrayList4.add(arrayList2.get(0));
                    arrayList2.remove(0);
                }
            } else {
                if (arrayList2.size() > 0) {
                    arrayList4.add(arrayList2.get(0));
                    arrayList2.remove(0);
                }
                if (aVar != null) {
                    arrayList4.add(aVar);
                }
            }
            if (arrayList3.size() > 0) {
                arrayList4.add(arrayList3.get(0));
                arrayList3.remove(0);
            }
        }
        int size = arrayList4.size();
        if (size > 0 && (aVar2 = (a) arrayList4.get(size - 1)) != null && !b(aVar2.f1319a) && aVar != null) {
            arrayList4.add(aVar);
        }
        return arrayList4;
    }

    private void a(ArrayList<a> arrayList) {
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<a> it2 = arrayList.iterator();
            String str = "";
            while (it2.hasNext()) {
                a next = it2.next();
                str = str + " \n Nearest IP: " + next.f1319a + " Port: " + next.f1320b + " Q Channel: " + next.c;
            }
            TXCLog.e("TXCIntelligentRoute", str);
        }
    }
}
