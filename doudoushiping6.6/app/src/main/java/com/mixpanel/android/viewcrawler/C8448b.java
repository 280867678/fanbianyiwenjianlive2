package com.mixpanel.android.viewcrawler;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.mixpanel.android.mpmetrics.C8369j;
import com.mixpanel.android.util.C8435f;
import com.mixpanel.android.viewcrawler.AbstractC8480l;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.mixpanel.android.viewcrawler.b */
/* loaded from: classes3.dex */
public class C8448b implements AbstractC8480l.AbstractC8492h {

    /* renamed from: e */
    private static final int f27281e = 128;

    /* renamed from: f */
    private static final int f27282f = 1000;

    /* renamed from: g */
    private static String f27283g = "MixpanelAPI.DynamicEventTracker";

    /* renamed from: a */
    private final C8369j f27284a;

    /* renamed from: b */
    private final Handler f27285b;

    /* renamed from: d */
    private final Map<C8451b, C8452c> f27287d = new HashMap();

    /* renamed from: c */
    private final Runnable f27286c = new RunnableC8450a();

    public C8448b(C8369j jVar, Handler handler) {
        this.f27284a = jVar;
        this.f27285b = handler;
    }

    @Override // com.mixpanel.android.viewcrawler.AbstractC8480l.AbstractC8492h
    /* renamed from: a */
    public void mo42242a(View view, String str, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("$text", m42350a(view));
            jSONObject.put("$from_binding", true);
            jSONObject.put(AopConstants.TIME_KEY, currentTimeMillis / 1000);
        } catch (JSONException e) {
            C8435f.m42384e(f27283g, "Can't format properties from view due to JSON issue", e);
        }
        if (z) {
            C8451b bVar = new C8451b(view, str);
            C8452c cVar = new C8452c(str, jSONObject, currentTimeMillis);
            synchronized (this.f27287d) {
                boolean isEmpty = this.f27287d.isEmpty();
                this.f27287d.put(bVar, cVar);
                if (isEmpty) {
                    this.f27285b.postDelayed(this.f27286c, 1000L);
                }
            }
            return;
        }
        this.f27284a.m42722a(str, jSONObject);
    }

    /* renamed from: com.mixpanel.android.viewcrawler.b$a */
    /* loaded from: classes3.dex */
    private final class RunnableC8450a implements Runnable {
        private RunnableC8450a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long currentTimeMillis = System.currentTimeMillis();
            synchronized (C8448b.this.f27287d) {
                Iterator it2 = C8448b.this.f27287d.entrySet().iterator();
                while (it2.hasNext()) {
                    C8452c cVar = (C8452c) ((Map.Entry) it2.next()).getValue();
                    if (currentTimeMillis - cVar.f27290a > 1000) {
                        C8448b.this.f27284a.m42722a(cVar.f27291b, cVar.f27292c);
                        it2.remove();
                    }
                }
                if (!C8448b.this.f27287d.isEmpty()) {
                    C8448b.this.f27285b.postDelayed(this, 500L);
                }
            }
        }
    }

    /* renamed from: a */
    private static String m42350a(View view) {
        if (view instanceof TextView) {
            CharSequence text = ((TextView) view).getText();
            if (text != null) {
                return text.toString();
            }
            return null;
        } else if (!(view instanceof ViewGroup)) {
            return null;
        } else {
            StringBuilder sb = new StringBuilder();
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            boolean z = false;
            for (int i = 0; i < childCount && sb.length() < 128; i++) {
                String a = m42350a(viewGroup.getChildAt(i));
                if (a != null && a.length() > 0) {
                    if (z) {
                        sb.append(", ");
                    }
                    sb.append(a);
                    z = true;
                }
            }
            if (sb.length() > 128) {
                return sb.substring(0, 128);
            }
            if (z) {
                return sb.toString();
            }
            return null;
        }
    }

    /* renamed from: com.mixpanel.android.viewcrawler.b$b */
    /* loaded from: classes3.dex */
    private static class C8451b {

        /* renamed from: a */
        private final int f27289a;

        public C8451b(View view, String str) {
            this.f27289a = view.hashCode() ^ str.hashCode();
        }

        public boolean equals(Object obj) {
            return (obj instanceof C8451b) && this.f27289a == obj.hashCode();
        }

        public int hashCode() {
            return this.f27289a;
        }
    }

    /* renamed from: com.mixpanel.android.viewcrawler.b$c */
    /* loaded from: classes3.dex */
    private static class C8452c {

        /* renamed from: a */
        public final long f27290a;

        /* renamed from: b */
        public final String f27291b;

        /* renamed from: c */
        public final JSONObject f27292c;

        public C8452c(String str, JSONObject jSONObject, long j) {
            this.f27291b = str;
            this.f27292c = jSONObject;
            this.f27290a = j;
        }
    }
}
