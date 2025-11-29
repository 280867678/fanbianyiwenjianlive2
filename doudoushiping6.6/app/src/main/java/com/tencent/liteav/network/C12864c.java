package com.tencent.liteav.network;

import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p364f.C12451b;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.socialize.net.dplus.C16398a;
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

/* renamed from: com.tencent.liteav.network.c */
/* loaded from: classes5.dex */
class C12864c {

    /* renamed from: c */
    private final String f44808c = "http://tcdns.myqcloud.com/queryip";

    /* renamed from: d */
    private final String f44809d = "forward_stream";

    /* renamed from: e */
    private final String f44810e = "forward_num";

    /* renamed from: f */
    private final String f44811f = "request_type";

    /* renamed from: g */
    private final String f44812g = C16041ao.f49865ar;

    /* renamed from: h */
    private final String f44813h = "51451748-d8f2-4629-9071-db2983aa7251";

    /* renamed from: a */
    public AbstractC12863b f44806a = null;

    /* renamed from: b */
    public int f44807b = 5;

    /* renamed from: i */
    private Thread f44814i = null;

    /* renamed from: a */
    public void m28164a(final String str, final int i) {
        this.f44814i = new Thread("TXCPushRoute") { // from class: com.tencent.liteav.network.c.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                if (C12864c.this.f44806a != null) {
                    ArrayList<C12851a> arrayList = new ArrayList<>();
                    for (int i2 = 0; i2 < 5; i2++) {
                        try {
                            String b = C12864c.this.m28159b(str, i);
                            try {
                                JSONObject jSONObject = new JSONObject(b);
                                if (jSONObject.has("use") && jSONObject.getInt("use") == 0) {
                                    break;
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            arrayList = C12864c.this.m28165a(b);
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        if (arrayList != null && arrayList.size() > 0) {
                            break;
                        }
                        sleep(1000L, 0);
                    }
                    C12864c.this.f44806a.onFetchDone(0, arrayList);
                }
            }
        };
        this.f44814i.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public String m28159b(String str, int i) {
        InputStream c;
        StringBuffer stringBuffer = new StringBuffer("");
        try {
            c = m28157c(str, i);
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

    /* renamed from: c */
    private InputStream m28157c(String str, int i) throws IOException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("http://tcdns.myqcloud.com/queryip").openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setRequestProperty("forward_stream", str);
            httpURLConnection.setRequestProperty("forward_num", "2");
            httpURLConnection.setRequestProperty(C16041ao.f49865ar, TXCCommonUtil.getSDKVersionStr());
            if (i == 1) {
                httpURLConnection.setRequestProperty("request_type", "1");
            } else if (i == 2) {
                httpURLConnection.setRequestProperty("request_type", "2");
            } else {
                httpURLConnection.setRequestProperty("request_type", "3");
            }
            if (this.f44807b > 0) {
                httpURLConnection.setConnectTimeout(this.f44807b * 1000);
                httpURLConnection.setReadTimeout(this.f44807b * 1000);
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
    /* renamed from: a */
    public ArrayList<C12851a> m28165a(String str) {
        JSONArray jSONArray;
        ArrayList<C12851a> arrayList = new ArrayList<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.getInt(TransferTable.f7661e) != 0 || (jSONArray = jSONObject.getJSONObject(C16398a.f51310e).getJSONArray("list")) == null) {
                return null;
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                C12851a a = m28161a((JSONObject) jSONArray.opt(i));
                if (a != null && a.f44783c) {
                    arrayList.add(a);
                }
            }
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                C12851a a2 = m28161a((JSONObject) jSONArray.opt(i2));
                if (a2 != null && !a2.f44783c) {
                    arrayList.add(a2);
                }
            }
            if (C12451b.m29990a().m29981a("Network", "EnableRouteOptimize") != 1 || !C12887m.m28097a().m28089c()) {
                long a3 = C12451b.m29990a().m29981a("Network", "RouteSamplingMaxCount");
                if (a3 >= 1) {
                    long a4 = C12887m.m28097a().m28095a("51451748-d8f2-4629-9071-db2983aa7251");
                    if (a4 <= a3) {
                        arrayList = m28162a(arrayList, false);
                        C12887m.m28097a().m28094a("51451748-d8f2-4629-9071-db2983aa7251", a4 + 1);
                    }
                }
                m28163a(arrayList);
                return arrayList;
            }
            ArrayList<C12851a> a5 = m28162a(arrayList, true);
            m28163a(a5);
            return a5;
        } catch (JSONException e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: a */
    private C12851a m28161a(JSONObject jSONObject) {
        C12851a aVar = new C12851a();
        try {
            aVar.f44781a = jSONObject.getString("ip");
            aVar.f44782b = jSONObject.getString("port");
            aVar.f44785e = 0;
            aVar.f44783c = false;
            aVar.f44784d = m28160b(aVar.f44781a);
            if (jSONObject.has("type") && jSONObject.getInt("type") == 2) {
                aVar.f44783c = true;
            }
            return aVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private boolean m28160b(String str) {
        if (str != null) {
            for (String str2 : str.split("[.]")) {
                if (!m28158c(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    private boolean m28158c(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private ArrayList<C12851a> m28162a(ArrayList<C12851a> arrayList, boolean z) {
        C12851a aVar;
        C12851a aVar2;
        C12851a aVar3 = null;
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<C12851a> it2 = arrayList.iterator();
        loop0: while (true) {
            aVar = aVar3;
            while (it2.hasNext()) {
                aVar3 = it2.next();
                if (aVar3.f44783c) {
                    arrayList2.add(aVar3);
                } else if (aVar3.f44784d) {
                    break;
                } else {
                    arrayList3.add(aVar3);
                }
            }
        }
        ArrayList<C12851a> arrayList4 = new ArrayList<>();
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
        if (size > 0 && (aVar2 = (C12851a) arrayList4.get(size - 1)) != null && !m28160b(aVar2.f44781a) && aVar != null) {
            arrayList4.add(aVar);
        }
        return arrayList4;
    }

    /* renamed from: a */
    private void m28163a(ArrayList<C12851a> arrayList) {
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<C12851a> it2 = arrayList.iterator();
            String str = "";
            while (it2.hasNext()) {
                C12851a next = it2.next();
                str = str + " \n Nearest IP: " + next.f44781a + " Port: " + next.f44782b + " Q Channel: " + next.f44783c;
            }
            TXCLog.m29916e("TXCIntelligentRoute", str);
        }
    }
}
