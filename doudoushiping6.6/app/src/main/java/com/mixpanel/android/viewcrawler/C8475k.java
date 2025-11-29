package com.mixpanel.android.viewcrawler;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64OutputStream;
import android.util.DisplayMetrics;
import android.util.JsonWriter;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.amazonaws.services.p092s3.internal.Constants;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.mixpanel.android.mpmetrics.AbstractC8397q;
import com.mixpanel.android.mpmetrics.C8368i;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

@TargetApi(16)
/* renamed from: com.mixpanel.android.viewcrawler.k */
/* loaded from: classes3.dex */
class C8475k {

    /* renamed from: g */
    private static final int f27399g = 255;

    /* renamed from: h */
    private static final String f27400h = "MixpanelAPI.Snapshot";

    /* renamed from: a */
    private final C8368i f27401a;

    /* renamed from: c */
    private final List<C8462f> f27403c;

    /* renamed from: f */
    private final AbstractC8397q f27406f;

    /* renamed from: e */
    private final Handler f27405e = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    private final CallableC8478c f27402b = new CallableC8478c();

    /* renamed from: d */
    private final C8477b f27404d = new C8477b(255);

    public C8475k(Context context, List<C8462f> list, AbstractC8397q qVar) {
        this.f27401a = C8368i.m42788a(context);
        this.f27403c = list;
        this.f27406f = qVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m42266a(com.mixpanel.android.viewcrawler.C8464h<android.app.Activity> r11, java.io.OutputStream r12) throws java.io.IOException {
        /*
            r10 = this;
            java.lang.String r0 = "MixpanelAPI.Snapshot"
            com.mixpanel.android.viewcrawler.k$c r1 = r10.f27402b
            r1.m42259a(r11)
            java.util.concurrent.FutureTask r11 = new java.util.concurrent.FutureTask
            com.mixpanel.android.viewcrawler.k$c r1 = r10.f27402b
            r11.<init>(r1)
            android.os.Handler r1 = r10.f27405e
            r1.post(r11)
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter
            r1.<init>(r12)
            java.util.List r2 = java.util.Collections.emptyList()
            java.lang.String r3 = "["
            r1.write(r3)
            r3 = 1
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.util.concurrent.ExecutionException -> L2c java.util.concurrent.TimeoutException -> L33 java.lang.InterruptedException -> L3a
            java.lang.Object r11 = r11.get(r3, r5)     // Catch: java.util.concurrent.ExecutionException -> L2c java.util.concurrent.TimeoutException -> L33 java.lang.InterruptedException -> L3a
            java.util.List r11 = (java.util.List) r11     // Catch: java.util.concurrent.ExecutionException -> L2c java.util.concurrent.TimeoutException -> L33 java.lang.InterruptedException -> L3a
            goto L41
        L2c:
            r11 = move-exception
            java.lang.String r3 = "Exception thrown during screenshot attempt"
            com.mixpanel.android.util.C8435f.m42384e(r0, r3, r11)
            goto L40
        L33:
            r11 = move-exception
            java.lang.String r3 = "Screenshot took more than 1 second to be scheduled and executed. No screenshot will be sent."
            com.mixpanel.android.util.C8435f.m42388c(r0, r3, r11)
            goto L40
        L3a:
            r11 = move-exception
            java.lang.String r3 = "Screenshot interrupted, no screenshot will be sent."
            com.mixpanel.android.util.C8435f.m42390b(r0, r3, r11)
        L40:
            r11 = r2
        L41:
            int r0 = r11.size()
            r2 = 0
            r3 = 0
        L47:
            if (r3 >= r0) goto Ld4
            java.lang.String r4 = ","
            if (r3 <= 0) goto L50
            r1.write(r4)
        L50:
            java.lang.Object r5 = r11.get(r3)
            com.mixpanel.android.viewcrawler.k$d r5 = (com.mixpanel.android.viewcrawler.C8475k.C8479d) r5
            java.lang.String r6 = "{"
            r1.write(r6)
            java.lang.String r6 = "\"activity\":"
            r1.write(r6)
            java.lang.String r6 = r5.f27414a
            java.lang.String r6 = org.json.JSONObject.quote(r6)
            r1.write(r6)
            r1.write(r4)
            java.lang.String r6 = "\"scale\":"
            r1.write(r6)
            r6 = 1
            java.lang.Object[] r6 = new java.lang.Object[r6]
            float r7 = r5.f27417d
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            r6[r2] = r7
            java.lang.String r7 = "%s"
            java.lang.String r6 = java.lang.String.format(r7, r6)
            r1.write(r6)
            r1.write(r4)
            java.lang.String r6 = "\"serialized_objects\":"
            r1.write(r6)
            android.util.JsonWriter r6 = new android.util.JsonWriter
            r6.<init>(r1)
            r6.beginObject()
            java.lang.String r7 = "rootObject"
            android.util.JsonWriter r7 = r6.name(r7)
            android.view.View r8 = r5.f27415b
            int r8 = r8.hashCode()
            long r8 = (long) r8
            r7.value(r8)
            java.lang.String r7 = "objects"
            r6.name(r7)
            android.view.View r7 = r5.f27415b
            r10.m42267a(r6, r7)
            r6.endObject()
            r6.flush()
            r1.write(r4)
            java.lang.String r4 = "\"screenshot\":"
            r1.write(r4)
            r1.flush()
            com.mixpanel.android.viewcrawler.k$a r4 = r5.f27416c
            android.graphics.Bitmap$CompressFormat r5 = android.graphics.Bitmap.CompressFormat.PNG
            r6 = 100
            r4.m42262a(r5, r6, r12)
            java.lang.String r4 = "}"
            r1.write(r4)
            int r3 = r3 + 1
            goto L47
        Ld4:
            java.lang.String r11 = "]"
            r1.write(r11)
            r1.flush()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.viewcrawler.C8475k.m42266a(com.mixpanel.android.viewcrawler.h, java.io.OutputStream):void");
    }

    /* renamed from: a */
    List<C8462f> m42268a() {
        return this.f27403c;
    }

    /* renamed from: a */
    void m42267a(JsonWriter jsonWriter, View view) throws IOException {
        jsonWriter.beginArray();
        m42265b(jsonWriter, view);
        jsonWriter.endArray();
    }

    /* renamed from: b */
    private void m42265b(JsonWriter jsonWriter, View view) throws IOException {
        float f;
        View childAt;
        if (view.getVisibility() != 4 || !this.f27401a.m42759w()) {
            int id = view.getId();
            String a = -1 == id ? null : this.f27406f.mo42506a(id);
            jsonWriter.beginObject();
            jsonWriter.name("hashCode").value(view.hashCode());
            jsonWriter.name("id").value(id);
            jsonWriter.name("mp_id_name").value(a);
            CharSequence contentDescription = view.getContentDescription();
            if (contentDescription == null) {
                jsonWriter.name("contentDescription").nullValue();
            } else {
                jsonWriter.name("contentDescription").value(contentDescription.toString());
            }
            Object tag = view.getTag();
            if (tag == null) {
                jsonWriter.name(C16398a.f51285S).nullValue();
            } else if (tag instanceof CharSequence) {
                jsonWriter.name(C16398a.f51285S).value(tag.toString());
            }
            jsonWriter.name("top").value(view.getTop());
            jsonWriter.name(C6639b.f21500I).value(view.getLeft());
            jsonWriter.name("width").value(view.getWidth());
            jsonWriter.name("height").value(view.getHeight());
            jsonWriter.name("scrollX").value(view.getScrollX());
            jsonWriter.name("scrollY").value(view.getScrollY());
            jsonWriter.name("visibility").value(view.getVisibility());
            float f2 = 0.0f;
            if (Build.VERSION.SDK_INT >= 11) {
                f2 = view.getTranslationX();
                f = view.getTranslationY();
            } else {
                f = 0.0f;
            }
            jsonWriter.name("translationX").value(f2);
            jsonWriter.name("translationY").value(f);
            jsonWriter.name("classes");
            jsonWriter.beginArray();
            Class<?> cls = view.getClass();
            do {
                jsonWriter.value(this.f27404d.get(cls));
                cls = cls.getSuperclass();
                if (cls == Object.class) {
                    break;
                }
            } while (cls != null);
            jsonWriter.endArray();
            m42264c(jsonWriter, view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                int[] rules = ((RelativeLayout.LayoutParams) layoutParams).getRules();
                jsonWriter.name("layoutRules");
                jsonWriter.beginArray();
                for (int i : rules) {
                    jsonWriter.value(i);
                }
                jsonWriter.endArray();
            }
            jsonWriter.name("subviews");
            jsonWriter.beginArray();
            boolean z = view instanceof ViewGroup;
            if (z) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    if (viewGroup.getChildAt(i2) != null) {
                        jsonWriter.value(childAt.hashCode());
                    }
                }
            }
            jsonWriter.endArray();
            jsonWriter.endObject();
            if (z) {
                ViewGroup viewGroup2 = (ViewGroup) view;
                int childCount2 = viewGroup2.getChildCount();
                for (int i3 = 0; i3 < childCount2; i3++) {
                    View childAt2 = viewGroup2.getChildAt(i3);
                    if (childAt2 != null) {
                        m42265b(jsonWriter, childAt2);
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private void m42264c(JsonWriter jsonWriter, View view) throws IOException {
        Object a;
        Class<?> cls = view.getClass();
        for (C8462f fVar : this.f27403c) {
            if (!(!fVar.f27333b.isAssignableFrom(cls) || fVar.f27334c == null || (a = fVar.f27334c.m42355a(view)) == null)) {
                if (a instanceof Number) {
                    jsonWriter.name(fVar.f27332a).value((Number) a);
                } else if (a instanceof Boolean) {
                    jsonWriter.name(fVar.f27332a).value(((Boolean) a).booleanValue());
                } else if (a instanceof ColorStateList) {
                    jsonWriter.name(fVar.f27332a).value(Integer.valueOf(((ColorStateList) a).getDefaultColor()));
                } else if (a instanceof Drawable) {
                    Drawable drawable = (Drawable) a;
                    Rect bounds = drawable.getBounds();
                    jsonWriter.name(fVar.f27332a);
                    jsonWriter.beginObject();
                    jsonWriter.name("classes");
                    jsonWriter.beginArray();
                    for (Class<?> cls2 = drawable.getClass(); cls2 != Object.class; cls2 = cls2.getSuperclass()) {
                        jsonWriter.value(cls2.getCanonicalName());
                    }
                    jsonWriter.endArray();
                    jsonWriter.name("dimensions");
                    jsonWriter.beginObject();
                    jsonWriter.name(C6639b.f21500I).value(bounds.left);
                    jsonWriter.name(C6639b.f21502K).value(bounds.right);
                    jsonWriter.name("top").value(bounds.top);
                    jsonWriter.name("bottom").value(bounds.bottom);
                    jsonWriter.endObject();
                    if (drawable instanceof ColorDrawable) {
                        jsonWriter.name(C6639b.f21530z).value(((ColorDrawable) drawable).getColor());
                    }
                    jsonWriter.endObject();
                } else {
                    jsonWriter.name(fVar.f27332a).value(a.toString());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.viewcrawler.k$b */
    /* loaded from: classes3.dex */
    public static class C8477b extends LruCache<Class<?>, String> {
        public C8477b(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public String create(Class<?> cls) {
            return cls.getCanonicalName();
        }
    }

    /* renamed from: com.mixpanel.android.viewcrawler.k$c */
    /* loaded from: classes3.dex */
    private static class CallableC8478c implements Callable<List<C8479d>> {

        /* renamed from: a */
        private C8464h<Activity> f27409a;

        /* renamed from: e */
        private final int f27413e = 160;

        /* renamed from: c */
        private final DisplayMetrics f27411c = new DisplayMetrics();

        /* renamed from: b */
        private final List<C8479d> f27410b = new ArrayList();

        /* renamed from: d */
        private final C8476a f27412d = new C8476a();

        /* renamed from: a */
        public void m42259a(C8464h<Activity> hVar) {
            this.f27409a = hVar;
        }

        /* renamed from: a */
        public List<C8479d> call() throws Exception {
            this.f27410b.clear();
            for (Activity activity : this.f27409a.m42325a()) {
                String canonicalName = activity.getClass().getCanonicalName();
                View rootView = activity.getWindow().getDecorView().getRootView();
                activity.getWindowManager().getDefaultDisplay().getMetrics(this.f27411c);
                this.f27410b.add(new C8479d(canonicalName, rootView));
            }
            int size = this.f27410b.size();
            for (int i = 0; i < size; i++) {
                m42258a(this.f27410b.get(i));
            }
            return this.f27410b;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00d2  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void m42258a(com.mixpanel.android.viewcrawler.C8475k.C8479d r14) {
            /*
                Method dump skipped, instructions count: 226
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.viewcrawler.C8475k.CallableC8478c.m42258a(com.mixpanel.android.viewcrawler.k$d):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.viewcrawler.k$a */
    /* loaded from: classes3.dex */
    public static class C8476a {

        /* renamed from: b */
        private final Paint f27408b = new Paint(2);

        /* renamed from: a */
        private Bitmap f27407a = null;

        /* renamed from: a */
        public synchronized void m42263a(int i, int i2, int i3, Bitmap bitmap) {
            if (!(this.f27407a != null && this.f27407a.getWidth() == i && this.f27407a.getHeight() == i2)) {
                try {
                    this.f27407a = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                } catch (OutOfMemoryError unused) {
                    this.f27407a = null;
                }
                if (this.f27407a != null) {
                    this.f27407a.setDensity(i3);
                }
            }
            if (this.f27407a != null) {
                new Canvas(this.f27407a).drawBitmap(bitmap, 0.0f, 0.0f, this.f27408b);
            }
        }

        /* renamed from: a */
        public synchronized void m42262a(Bitmap.CompressFormat compressFormat, int i, OutputStream outputStream) throws IOException {
            if (!(this.f27407a == null || this.f27407a.getWidth() == 0 || this.f27407a.getHeight() == 0)) {
                outputStream.write(34);
                Base64OutputStream base64OutputStream = new Base64OutputStream(outputStream, 2);
                this.f27407a.compress(Bitmap.CompressFormat.PNG, 100, base64OutputStream);
                base64OutputStream.flush();
                outputStream.write(34);
            }
            outputStream.write(Constants.f8361n.getBytes());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.viewcrawler.k$d */
    /* loaded from: classes3.dex */
    public static class C8479d {

        /* renamed from: a */
        public final String f27414a;

        /* renamed from: b */
        public final View f27415b;

        /* renamed from: c */
        public C8476a f27416c = null;

        /* renamed from: d */
        public float f27417d = 1.0f;

        public C8479d(String str, View view) {
            this.f27414a = str;
            this.f27415b = view;
        }
    }
}
