package com.mixpanel.android.mpmetrics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import com.mixpanel.android.mpmetrics.InAppNotification;
import com.mixpanel.android.util.C8435f;
import com.mixpanel.android.util.ImageStore;
import com.mixpanel.android.util.RemoteService;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class DecideChecker {

    /* renamed from: a */
    private static final String f26699a = "MixpanelAPI.DChecker";

    /* renamed from: g */
    private static final JSONArray f26700g = new JSONArray();

    /* renamed from: h */
    private static final String f26701h = "notifications";

    /* renamed from: i */
    private static final String f26702i = "event_bindings";

    /* renamed from: j */
    private static final String f26703j = "variants";

    /* renamed from: k */
    private static final String f26704k = "automatic_events";

    /* renamed from: l */
    private static final String f26705l = "integrations";

    /* renamed from: b */
    private final C8368i f26706b;

    /* renamed from: c */
    private final Context f26707c;

    /* renamed from: d */
    private final Map<String, C8360f> f26708d = new HashMap();

    /* renamed from: e */
    private final ImageStore f26709e;

    /* renamed from: f */
    private final C8407w f26710f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mixpanel.android.mpmetrics.DecideChecker$a */
    /* loaded from: classes3.dex */
    public static class C8317a {

        /* renamed from: a */
        public final List<InAppNotification> f26711a = new ArrayList();

        /* renamed from: b */
        public final List<InAppNotification> f26712b = new ArrayList();

        /* renamed from: c */
        public JSONArray f26713c = DecideChecker.f26700g;

        /* renamed from: d */
        public JSONArray f26714d = DecideChecker.f26700g;

        /* renamed from: e */
        public boolean f26715e = false;

        /* renamed from: f */
        public JSONArray f26716f;
    }

    public DecideChecker(Context context, C8368i iVar) {
        this.f26707c = context;
        this.f26706b = iVar;
        this.f26709e = m43076a(context);
        this.f26710f = C8407w.m42488a(context);
    }

    /* renamed from: a */
    protected ImageStore m43076a(Context context) {
        return new ImageStore(context, "DecideChecker");
    }

    /* renamed from: a */
    public void m43073a(C8360f fVar) {
        this.f26708d.put(fVar.m42822a(), fVar);
    }

    /* renamed from: a */
    public void m43070a(String str, RemoteService remoteService) throws RemoteService.ServiceUnavailableException {
        C8360f fVar = this.f26708d.get(str);
        if (fVar != null) {
            try {
                C8317a a = m43069a(fVar.m42822a(), fVar.m42815b(), remoteService);
                if (a != null) {
                    fVar.m42817a(a.f26711a, a.f26712b, a.f26713c, a.f26714d, a.f26715e, a.f26716f);
                }
            } catch (UnintelligibleMessageException e) {
                C8435f.m42384e(f26699a, e.getMessage(), e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class UnintelligibleMessageException extends Exception {
        private static final long serialVersionUID = -6501269367559104957L;

        public UnintelligibleMessageException(String str, JSONException jSONException) {
            super(str, jSONException);
        }
    }

    /* renamed from: a */
    private void m43068a(Iterator<InAppNotification> it2) throws RemoteService.ServiceUnavailableException {
        while (it2.hasNext()) {
            InAppNotification next = it2.next();
            Bitmap a = m43074a(next, this.f26707c);
            if (a == null) {
                C8435f.m42389c(f26699a, "Could not retrieve image for notification " + next.m43040c() + ", will not show the notification.");
                it2.remove();
            } else {
                next.m43044a(a);
            }
        }
    }

    /* renamed from: a */
    private C8317a m43069a(String str, String str2, RemoteService remoteService) throws RemoteService.ServiceUnavailableException, UnintelligibleMessageException {
        String b = m43065b(str, str2, remoteService);
        C8435f.m42394a(f26699a, "Mixpanel decide server response was:\n" + b);
        if (b == null) {
            return null;
        }
        C8317a a = m43071a(b);
        m43068a(a.f26711a.iterator());
        m43068a(a.f26712b.iterator());
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<com.mixpanel.android.mpmetrics.InAppNotification> m43067a(org.json.JSONObject r9) {
        /*
            java.lang.String r0 = "Received a strange response from notifications service: "
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r2 = "notifications"
            boolean r3 = r9.has(r2)
            java.lang.String r4 = "MixpanelAPI.DChecker"
            if (r3 == 0) goto L2a
            org.json.JSONArray r9 = r9.getJSONArray(r2)     // Catch: org.json.JSONException -> L16
            goto L2b
        L16:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Mixpanel endpoint returned non-array JSON for notifications: "
            r2.append(r3)
            r2.append(r9)
            java.lang.String r9 = r2.toString()
            com.mixpanel.android.util.C8435f.m42385e(r4, r9)
        L2a:
            r9 = 0
        L2b:
            if (r9 == 0) goto Lc5
            r2 = 0
            r3 = 0
            r5 = 0
        L30:
            int r6 = r9.length()
            if (r2 >= r6) goto Lc5
            org.json.JSONObject r6 = r9.getJSONObject(r2)     // Catch: java.lang.OutOfMemoryError -> L78 com.mixpanel.android.mpmetrics.BadDecideObjectException -> L92 org.json.JSONException -> Laa
            java.lang.String r7 = "display_triggers"
            boolean r7 = r6.has(r7)     // Catch: java.lang.OutOfMemoryError -> L78 com.mixpanel.android.mpmetrics.BadDecideObjectException -> L92 org.json.JSONException -> Laa
            r8 = 2
            if (r7 == 0) goto L4a
            if (r5 < r8) goto L47
            goto Lc1
        L47:
            int r5 = r5 + 1
            goto L50
        L4a:
            if (r3 < r8) goto L4e
            goto Lc1
        L4e:
            int r3 = r3 + 1
        L50:
            java.lang.String r7 = "type"
            java.lang.String r7 = r6.getString(r7)     // Catch: java.lang.OutOfMemoryError -> L78 com.mixpanel.android.mpmetrics.BadDecideObjectException -> L92 org.json.JSONException -> Laa
            java.lang.String r8 = "takeover"
            boolean r8 = r7.equalsIgnoreCase(r8)     // Catch: java.lang.OutOfMemoryError -> L78 com.mixpanel.android.mpmetrics.BadDecideObjectException -> L92 org.json.JSONException -> Laa
            if (r8 == 0) goto L67
            com.mixpanel.android.mpmetrics.TakeoverInAppNotification r7 = new com.mixpanel.android.mpmetrics.TakeoverInAppNotification     // Catch: java.lang.OutOfMemoryError -> L78 com.mixpanel.android.mpmetrics.BadDecideObjectException -> L92 org.json.JSONException -> Laa
            r7.<init>(r6)     // Catch: java.lang.OutOfMemoryError -> L78 com.mixpanel.android.mpmetrics.BadDecideObjectException -> L92 org.json.JSONException -> Laa
            r1.add(r7)     // Catch: java.lang.OutOfMemoryError -> L78 com.mixpanel.android.mpmetrics.BadDecideObjectException -> L92 org.json.JSONException -> Laa
            goto Lc1
        L67:
            java.lang.String r8 = "mini"
            boolean r7 = r7.equalsIgnoreCase(r8)     // Catch: java.lang.OutOfMemoryError -> L78 com.mixpanel.android.mpmetrics.BadDecideObjectException -> L92 org.json.JSONException -> Laa
            if (r7 == 0) goto Lc1
            com.mixpanel.android.mpmetrics.MiniInAppNotification r7 = new com.mixpanel.android.mpmetrics.MiniInAppNotification     // Catch: java.lang.OutOfMemoryError -> L78 com.mixpanel.android.mpmetrics.BadDecideObjectException -> L92 org.json.JSONException -> Laa
            r7.<init>(r6)     // Catch: java.lang.OutOfMemoryError -> L78 com.mixpanel.android.mpmetrics.BadDecideObjectException -> L92 org.json.JSONException -> Laa
            r1.add(r7)     // Catch: java.lang.OutOfMemoryError -> L78 com.mixpanel.android.mpmetrics.BadDecideObjectException -> L92 org.json.JSONException -> Laa
            goto Lc1
        L78:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Not enough memory to show load notification from package: "
            r7.append(r8)
            java.lang.String r8 = r9.toString()
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            com.mixpanel.android.util.C8435f.m42384e(r4, r7, r6)
            goto Lc1
        L92:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r0)
            java.lang.String r8 = r9.toString()
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            com.mixpanel.android.util.C8435f.m42384e(r4, r7, r6)
            goto Lc1
        Laa:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r0)
            java.lang.String r8 = r9.toString()
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            com.mixpanel.android.util.C8435f.m42384e(r4, r7, r6)
        Lc1:
            int r2 = r2 + 1
            goto L30
        Lc5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.mpmetrics.DecideChecker.m43067a(org.json.JSONObject):java.util.List");
    }

    /* renamed from: a */
    static C8317a m43071a(String str) throws UnintelligibleMessageException {
        C8317a aVar = new C8317a();
        try {
            JSONObject jSONObject = new JSONObject(str);
            for (InAppNotification inAppNotification : m43067a(jSONObject)) {
                if (inAppNotification.m43030n()) {
                    aVar.f26712b.add(inAppNotification);
                } else {
                    aVar.f26711a.add(inAppNotification);
                }
            }
            if (jSONObject.has(f26702i)) {
                try {
                    aVar.f26713c = jSONObject.getJSONArray(f26702i);
                } catch (JSONException unused) {
                    C8435f.m42385e(f26699a, "Mixpanel endpoint returned non-array JSON for event bindings: " + jSONObject);
                }
            }
            if (jSONObject.has(f26703j)) {
                try {
                    aVar.f26714d = jSONObject.getJSONArray(f26703j);
                } catch (JSONException unused2) {
                    C8435f.m42385e(f26699a, "Mixpanel endpoint returned non-array JSON for variants: " + jSONObject);
                }
            }
            if (jSONObject.has(f26704k)) {
                try {
                    aVar.f26715e = jSONObject.getBoolean(f26704k);
                } catch (JSONException unused3) {
                    C8435f.m42385e(f26699a, "Mixpanel endpoint returned a non boolean value for automatic events: " + jSONObject);
                }
            }
            if (jSONObject.has(f26705l)) {
                try {
                    aVar.f26716f = jSONObject.getJSONArray(f26705l);
                } catch (JSONException unused4) {
                    C8435f.m42385e(f26699a, "Mixpanel endpoint returned a non-array JSON for integrations: " + jSONObject);
                }
            }
            return aVar;
        } catch (JSONException e) {
            throw new UnintelligibleMessageException("Mixpanel endpoint returned unparsable result:\n" + str, e);
        }
    }

    /* renamed from: b */
    private String m43065b(String str, String str2, RemoteService remoteService) throws RemoteService.ServiceUnavailableException {
        try {
            String encode = URLEncoder.encode(str, "utf-8");
            String encode2 = str2 != null ? URLEncoder.encode(str2, "utf-8") : null;
            StringBuilder sb = new StringBuilder();
            sb.append("?version=1&lib=android&token=");
            sb.append(encode);
            if (encode2 != null) {
                sb.append("&distinct_id=");
                sb.append(encode2);
            }
            sb.append("&properties=");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("$android_lib_version", "5.8.8");
                jSONObject.putOpt("$android_app_version", this.f26710f.m42489a());
                jSONObject.putOpt("$android_version", Build.VERSION.RELEASE);
                jSONObject.putOpt("$android_app_release", this.f26710f.m42487b());
                jSONObject.putOpt("$android_device_model", Build.MODEL);
                sb.append(URLEncoder.encode(jSONObject.toString(), "utf-8"));
            } catch (Exception e) {
                C8435f.m42384e(f26699a, "Exception constructing properties JSON", e.getCause());
            }
            String str3 = this.f26706b.m42764r() + sb.toString();
            C8435f.m42394a(f26699a, "Querying decide server, url: " + str3);
            byte[] a = m43072a(remoteService, this.f26707c, str3);
            if (a == null) {
                return null;
            }
            try {
                return new String(a, "UTF-8");
            } catch (UnsupportedEncodingException e2) {
                throw new RuntimeException("UTF not supported on this platform?", e2);
            }
        } catch (UnsupportedEncodingException e3) {
            throw new RuntimeException("Mixpanel library requires utf-8 string encoding to be available", e3);
        }
    }

    /* renamed from: a */
    private Bitmap m43074a(InAppNotification inAppNotification, Context context) throws RemoteService.ServiceUnavailableException {
        String[] strArr = {inAppNotification.m43033k(), inAppNotification.m43034j()};
        int a = m43075a(((WindowManager) context.getSystemService("window")).getDefaultDisplay());
        if (inAppNotification.mo42914e() == InAppNotification.Type.TAKEOVER && a >= 720) {
            strArr = new String[]{inAppNotification.m43032l(), inAppNotification.m43033k(), inAppNotification.m43034j()};
        }
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            try {
                return this.f26709e.m42420b(str);
            } catch (ImageStore.CantGetImageException e) {
                C8435f.m42393a(f26699a, "Can't load image " + str + " for a notification", e);
            }
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static int m43075a(Display display) {
        if (Build.VERSION.SDK_INT < 13) {
            return display.getWidth();
        }
        Point point = new Point();
        display.getSize(point);
        return point.x;
    }

    /* renamed from: a */
    private static byte[] m43072a(RemoteService remoteService, Context context, String str) throws RemoteService.ServiceUnavailableException {
        C8368i a = C8368i.m42788a(context);
        if (!remoteService.mo42402a(context, a.m42791H())) {
            return null;
        }
        try {
            return remoteService.mo42399a(str, null, a.m42792G());
        } catch (FileNotFoundException e) {
            C8435f.m42393a(f26699a, "Cannot get " + str + ", file not found.", e);
            return null;
        } catch (OutOfMemoryError e2) {
            C8435f.m42384e(f26699a, "Out of memory when getting to " + str + ".", e2);
            return null;
        } catch (MalformedURLException e3) {
            C8435f.m42384e(f26699a, "Cannot interpret " + str + " as a URL.", e3);
            return null;
        } catch (IOException e4) {
            C8435f.m42393a(f26699a, "Cannot get " + str + ".", e4);
            return null;
        }
    }

    /* renamed from: b */
    public C8360f m43066b(String str) {
        return this.f26708d.get(str);
    }
}
