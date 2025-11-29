package com.opensource.svgaplayer;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.os.Handler;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import kotlin.jvm.p509a.AbstractC19534r;
import kotlin.p507io.C19491b;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010<\u001a\u00020=J\u000e\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u0005J\u0014\u0010>\u001a\u00020=2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050@JF\u0010A\u001a\u00020=26\u0010B\u001a2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\r2\u0006\u0010C\u001a\u00020\u0005Jp\u0010D\u001a\u00020=2`\u0010B\u001a\\\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00140\u00182\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010E\u001a\u00020=2\u0006\u0010F\u001a\u00020%2\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010E\u001a\u00020=2\u0006\u0010G\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010H\u001a\u00020=2\u0006\u0010I\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010H\u001a\u00020=2\u0006\u0010I\u001a\u00020)2\u0006\u0010C\u001a\u00020\u0005J\u001e\u0010H\u001a\u00020=2\u0006\u0010J\u001a\u00020\u00052\u0006\u0010K\u001a\u0002002\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010L\u001a\u00020=2\u0006\u0010M\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u0005R6\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0096\u0001\u0010\f\u001a~\u0012\u0004\u0012\u00020\u0005\u00124\u00122\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\r0\u0004j>\u0012\u0004\u0012\u00020\u0005\u00124\u00122\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\r`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u0016\u0010\u000bRë\u0001\u0010\u0017\u001aÒ\u0001\u0012\u0004\u0012\u00020\u0005\u0012^\u0012\\\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00140\u00180\u0004jh\u0012\u0004\u0012\u00020\u0005\u0012^\u0012\\\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00140\u0018`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u000bR6\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\t\"\u0004\b\u001f\u0010\u000bR6\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000bR6\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020%0\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020%`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\t\"\u0004\b'\u0010\u000bR6\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020)0\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020)`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\t\"\u0004\b+\u0010\u000bR6\u0010,\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\t\"\u0004\b.\u0010\u000bR6\u0010/\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002000\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000200`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\t\"\u0004\b2\u0010\u000bR\u001a\u00103\u001a\u00020\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R6\u00108\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002090\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000209`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\t\"\u0004\b;\u0010\u000b¨\u0006N"}, m10020e = {"Lcom/opensource/svgaplayer/SVGADynamicEntity;", "", "()V", "dynamicBoringLayoutText", "Ljava/util/HashMap;", "", "Landroid/text/BoringLayout;", "Lkotlin/collections/HashMap;", "getDynamicBoringLayoutText$library_release", "()Ljava/util/HashMap;", "setDynamicBoringLayoutText$library_release", "(Ljava/util/HashMap;)V", "dynamicDrawer", "Lkotlin/Function2;", "Landroid/graphics/Canvas;", "Lkotlin/ParameterName;", "name", "canvas", "", "frameIndex", "", "getDynamicDrawer$library_release", "setDynamicDrawer$library_release", "dynamicDrawerSized", "Lkotlin/Function4;", "width", "height", "getDynamicDrawerSized$library_release", "setDynamicDrawerSized$library_release", "dynamicHidden", "getDynamicHidden$library_release", "setDynamicHidden$library_release", "dynamicIClickArea", "Lcom/opensource/svgaplayer/IClickAreaListener;", "getDynamicIClickArea$library_release", "setDynamicIClickArea$library_release", "dynamicImage", "Landroid/graphics/Bitmap;", "getDynamicImage$library_release", "setDynamicImage$library_release", "dynamicStaticLayoutText", "Landroid/text/StaticLayout;", "getDynamicStaticLayoutText$library_release", "setDynamicStaticLayoutText$library_release", "dynamicText", "getDynamicText$library_release", "setDynamicText$library_release", "dynamicTextPaint", "Landroid/text/TextPaint;", "getDynamicTextPaint$library_release", "setDynamicTextPaint$library_release", "isTextDirty", "isTextDirty$library_release", "()Z", "setTextDirty$library_release", "(Z)V", "mClickMap", "", "getMClickMap$library_release", "setMClickMap$library_release", "clearDynamicObjects", "", "setClickArea", "clickKey", "", "setDynamicDrawer", "drawer", "forKey", "setDynamicDrawerSized", "setDynamicImage", "bitmap", "url", "setDynamicText", "layoutText", "text", "textPaint", "setHidden", "value", "library_release"})
/* renamed from: com.opensource.svgaplayer.f */
/* loaded from: classes4.dex */
public final class C11175f {
    @AbstractC21186d

    /* renamed from: a */
    private HashMap<String, Boolean> f38205a = new HashMap<>();
    @AbstractC21186d

    /* renamed from: b */
    private HashMap<String, Bitmap> f38206b = new HashMap<>();
    @AbstractC21186d

    /* renamed from: c */
    private HashMap<String, String> f38207c = new HashMap<>();
    @AbstractC21186d

    /* renamed from: d */
    private HashMap<String, TextPaint> f38208d = new HashMap<>();
    @AbstractC21186d

    /* renamed from: e */
    private HashMap<String, StaticLayout> f38209e = new HashMap<>();
    @AbstractC21186d

    /* renamed from: f */
    private HashMap<String, BoringLayout> f38210f = new HashMap<>();
    @AbstractC21186d

    /* renamed from: g */
    private HashMap<String, AbstractC19529m<Canvas, Integer, Boolean>> f38211g = new HashMap<>();
    @AbstractC21186d

    /* renamed from: h */
    private HashMap<String, int[]> f38212h = new HashMap<>();
    @AbstractC21186d

    /* renamed from: i */
    private HashMap<String, AbstractC11158b> f38213i = new HashMap<>();
    @AbstractC21186d

    /* renamed from: j */
    private HashMap<String, AbstractC19534r<Canvas, Integer, Integer, Integer, Boolean>> f38214j = new HashMap<>();

    /* renamed from: k */
    private boolean f38215k;

    @AbstractC21186d
    /* renamed from: a */
    public final HashMap<String, Boolean> m34406a() {
        return this.f38205a;
    }

    /* renamed from: a */
    public final void m34399a(@AbstractC21186d HashMap<String, Boolean> hashMap) {
        C19563ae.m10736f(hashMap, "<set-?>");
        this.f38205a = hashMap;
    }

    @AbstractC21186d
    /* renamed from: b */
    public final HashMap<String, Bitmap> m34393b() {
        return this.f38206b;
    }

    /* renamed from: b */
    public final void m34392b(@AbstractC21186d HashMap<String, Bitmap> hashMap) {
        C19563ae.m10736f(hashMap, "<set-?>");
        this.f38206b = hashMap;
    }

    @AbstractC21186d
    /* renamed from: c */
    public final HashMap<String, String> m34391c() {
        return this.f38207c;
    }

    /* renamed from: c */
    public final void m34390c(@AbstractC21186d HashMap<String, String> hashMap) {
        C19563ae.m10736f(hashMap, "<set-?>");
        this.f38207c = hashMap;
    }

    @AbstractC21186d
    /* renamed from: d */
    public final HashMap<String, TextPaint> m34389d() {
        return this.f38208d;
    }

    /* renamed from: d */
    public final void m34388d(@AbstractC21186d HashMap<String, TextPaint> hashMap) {
        C19563ae.m10736f(hashMap, "<set-?>");
        this.f38208d = hashMap;
    }

    @AbstractC21186d
    /* renamed from: e */
    public final HashMap<String, StaticLayout> m34387e() {
        return this.f38209e;
    }

    /* renamed from: e */
    public final void m34386e(@AbstractC21186d HashMap<String, StaticLayout> hashMap) {
        C19563ae.m10736f(hashMap, "<set-?>");
        this.f38209e = hashMap;
    }

    @AbstractC21186d
    /* renamed from: f */
    public final HashMap<String, BoringLayout> m34385f() {
        return this.f38210f;
    }

    /* renamed from: f */
    public final void m34384f(@AbstractC21186d HashMap<String, BoringLayout> hashMap) {
        C19563ae.m10736f(hashMap, "<set-?>");
        this.f38210f = hashMap;
    }

    @AbstractC21186d
    /* renamed from: g */
    public final HashMap<String, AbstractC19529m<Canvas, Integer, Boolean>> m34383g() {
        return this.f38211g;
    }

    /* renamed from: g */
    public final void m34382g(@AbstractC21186d HashMap<String, AbstractC19529m<Canvas, Integer, Boolean>> hashMap) {
        C19563ae.m10736f(hashMap, "<set-?>");
        this.f38211g = hashMap;
    }

    @AbstractC21186d
    /* renamed from: h */
    public final HashMap<String, int[]> m34381h() {
        return this.f38212h;
    }

    /* renamed from: h */
    public final void m34380h(@AbstractC21186d HashMap<String, int[]> hashMap) {
        C19563ae.m10736f(hashMap, "<set-?>");
        this.f38212h = hashMap;
    }

    @AbstractC21186d
    /* renamed from: i */
    public final HashMap<String, AbstractC11158b> m34379i() {
        return this.f38213i;
    }

    /* renamed from: i */
    public final void m34378i(@AbstractC21186d HashMap<String, AbstractC11158b> hashMap) {
        C19563ae.m10736f(hashMap, "<set-?>");
        this.f38213i = hashMap;
    }

    @AbstractC21186d
    /* renamed from: j */
    public final HashMap<String, AbstractC19534r<Canvas, Integer, Integer, Integer, Boolean>> m34377j() {
        return this.f38214j;
    }

    /* renamed from: j */
    public final void m34376j(@AbstractC21186d HashMap<String, AbstractC19534r<Canvas, Integer, Integer, Integer, Boolean>> hashMap) {
        C19563ae.m10736f(hashMap, "<set-?>");
        this.f38214j = hashMap;
    }

    /* renamed from: a */
    public final void m34395a(boolean z) {
        this.f38215k = z;
    }

    /* renamed from: k */
    public final boolean m34375k() {
        return this.f38215k;
    }

    /* renamed from: a */
    public final void m34394a(boolean z, @AbstractC21186d String forKey) {
        C19563ae.m10736f(forKey, "forKey");
        this.f38205a.put(forKey, Boolean.valueOf(z));
    }

    /* renamed from: a */
    public final void m34405a(@AbstractC21186d Bitmap bitmap, @AbstractC21186d String forKey) {
        C19563ae.m10736f(bitmap, "bitmap");
        C19563ae.m10736f(forKey, "forKey");
        this.f38206b.put(forKey, bitmap);
    }

    /* renamed from: a */
    public final void m34400a(@AbstractC21186d String url, @AbstractC21186d String forKey) {
        C19563ae.m10736f(url, "url");
        C19563ae.m10736f(forKey, "forKey");
        C11180g.f38224a.m34339a().execute(new RunnableC11178c(url, new Handler(), forKey));
    }

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m10020e = {"<anonymous>", "", "run"})
    /* renamed from: com.opensource.svgaplayer.f$c */
    /* loaded from: classes4.dex */
    static final class RunnableC11178c implements Runnable {

        /* renamed from: b */
        final /* synthetic */ String f38219b;

        /* renamed from: c */
        final /* synthetic */ Handler f38220c;

        /* renamed from: d */
        final /* synthetic */ String f38221d;

        RunnableC11178c(String str, Handler handler, String str2) {
            this.f38219b = str;
            this.f38220c = handler;
            this.f38221d = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            URLConnection openConnection = new URL(this.f38219b).openConnection();
            if (!(openConnection instanceof HttpURLConnection)) {
                openConnection = null;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            if (httpURLConnection != null) {
                try {
                    try {
                        httpURLConnection.setConnectTimeout(20000);
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.connect();
                        InputStream inputStream = httpURLConnection.getInputStream();
                        th = null;
                        try {
                            Bitmap decodeStream = BitmapFactory.decodeStream(inputStream);
                            if (decodeStream != null) {
                                Boolean.valueOf(this.f38220c.post(new RunnableC11179a(decodeStream, this)));
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } finally {
                                C19491b.m10940a(inputStream, th);
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused) {
                        }
                        throw th2;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    C19193bi biVar = C19193bi.f59810a;
                }
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable unused2) {
                }
            }
        }

        @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0005"}, m10020e = {"<anonymous>", "", "run", "com/opensource/svgaplayer/SVGADynamicEntity$setDynamicImage$1$1$1$1$1", "com/opensource/svgaplayer/SVGADynamicEntity$setDynamicImage$1$$special$$inlined$let$lambda$1", "com/opensource/svgaplayer/SVGADynamicEntity$setDynamicImage$1$$special$$inlined$use$lambda$1"})
        /* renamed from: com.opensource.svgaplayer.f$c$a */
        /* loaded from: classes4.dex */
        static final class RunnableC11179a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ Bitmap f38222a;

            /* renamed from: b */
            final /* synthetic */ RunnableC11178c f38223b;

            RunnableC11179a(Bitmap bitmap, RunnableC11178c cVar) {
                this.f38222a = bitmap;
                this.f38223b = cVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C11175f.this.m34405a(this.f38222a, this.f38223b.f38221d);
            }
        }
    }

    /* renamed from: a */
    public final void m34401a(@AbstractC21186d String text, @AbstractC21186d TextPaint textPaint, @AbstractC21186d String forKey) {
        C19563ae.m10736f(text, "text");
        C19563ae.m10736f(textPaint, "textPaint");
        C19563ae.m10736f(forKey, "forKey");
        this.f38215k = true;
        this.f38207c.put(forKey, text);
        this.f38208d.put(forKey, textPaint);
    }

    /* renamed from: a */
    public final void m34403a(@AbstractC21186d StaticLayout layoutText, @AbstractC21186d String forKey) {
        C19563ae.m10736f(layoutText, "layoutText");
        C19563ae.m10736f(forKey, "forKey");
        this.f38215k = true;
        this.f38209e.put(forKey, layoutText);
    }

    /* renamed from: a */
    public final void m34404a(@AbstractC21186d BoringLayout layoutText, @AbstractC21186d String forKey) {
        C19563ae.m10736f(layoutText, "layoutText");
        C19563ae.m10736f(forKey, "forKey");
        this.f38215k = true;
        if (BoringLayout.isBoring(layoutText.getText(), layoutText.getPaint()) != null) {
            this.f38210f.put(forKey, layoutText);
        }
    }

    /* renamed from: a */
    public final void m34397a(@AbstractC21186d AbstractC19529m<? super Canvas, ? super Integer, Boolean> drawer, @AbstractC21186d String forKey) {
        C19563ae.m10736f(drawer, "drawer");
        C19563ae.m10736f(forKey, "forKey");
        this.f38211g.put(forKey, drawer);
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, m10020e = {"com/opensource/svgaplayer/SVGADynamicEntity$setClickArea$1", "Lcom/opensource/svgaplayer/IClickAreaListener;", "onResponseArea", "", TransferTable.f7663g, "", "x0", "", "y0", "x1", "y1", "library_release"})
    /* renamed from: com.opensource.svgaplayer.f$a */
    /* loaded from: classes4.dex */
    public static final class C11176a implements AbstractC11158b {
        C11176a() {
        }

        @Override // com.opensource.svgaplayer.AbstractC11158b
        /* renamed from: a */
        public void mo34373a(@AbstractC21186d String key, int i, int i2, int i3, int i4) {
            C19563ae.m10736f(key, "key");
            HashMap<String, int[]> h = C11175f.this.m34381h();
            if (h.get(key) == null) {
                h.put(key, new int[]{i, i2, i3, i4});
                return;
            }
            int[] iArr = h.get(key);
            if (iArr != null) {
                iArr[0] = i;
                iArr[1] = i2;
                iArr[2] = i3;
                iArr[3] = i4;
            }
        }
    }

    /* renamed from: a */
    public final void m34398a(@AbstractC21186d List<String> clickKey) {
        C19563ae.m10736f(clickKey, "clickKey");
        for (String str : clickKey) {
            this.f38213i.put(str, new C11176a());
        }
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, m10020e = {"com/opensource/svgaplayer/SVGADynamicEntity$setClickArea$2", "Lcom/opensource/svgaplayer/IClickAreaListener;", "onResponseArea", "", TransferTable.f7663g, "", "x0", "", "y0", "x1", "y1", "library_release"})
    /* renamed from: com.opensource.svgaplayer.f$b */
    /* loaded from: classes4.dex */
    public static final class C11177b implements AbstractC11158b {
        C11177b() {
        }

        @Override // com.opensource.svgaplayer.AbstractC11158b
        /* renamed from: a */
        public void mo34373a(@AbstractC21186d String key, int i, int i2, int i3, int i4) {
            C19563ae.m10736f(key, "key");
            HashMap<String, int[]> h = C11175f.this.m34381h();
            if (h.get(key) == null) {
                h.put(key, new int[]{i, i2, i3, i4});
                return;
            }
            int[] iArr = h.get(key);
            if (iArr != null) {
                iArr[0] = i;
                iArr[1] = i2;
                iArr[2] = i3;
                iArr[3] = i4;
            }
        }
    }

    /* renamed from: a */
    public final void m34402a(@AbstractC21186d String clickKey) {
        C19563ae.m10736f(clickKey, "clickKey");
        this.f38213i.put(clickKey, new C11177b());
    }

    /* renamed from: a */
    public final void m34396a(@AbstractC21186d AbstractC19534r<? super Canvas, ? super Integer, ? super Integer, ? super Integer, Boolean> drawer, @AbstractC21186d String forKey) {
        C19563ae.m10736f(drawer, "drawer");
        C19563ae.m10736f(forKey, "forKey");
        this.f38214j.put(forKey, drawer);
    }

    /* renamed from: l */
    public final void m34374l() {
        this.f38215k = true;
        this.f38205a.clear();
        this.f38206b.clear();
        this.f38207c.clear();
        this.f38208d.clear();
        this.f38209e.clear();
        this.f38210f.clear();
        this.f38211g.clear();
        this.f38213i.clear();
        this.f38212h.clear();
        this.f38214j.clear();
    }
}
