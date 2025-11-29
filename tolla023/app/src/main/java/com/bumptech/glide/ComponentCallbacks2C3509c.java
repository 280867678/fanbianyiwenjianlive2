package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.C3511d;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C3589k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.p279o.C3706k;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.load.p279o.p281b0.AbstractC3664h;
import com.bumptech.glide.load.p283p.C3738a;
import com.bumptech.glide.load.p283p.C3742b;
import com.bumptech.glide.load.p283p.C3749c;
import com.bumptech.glide.load.p283p.C3750d;
import com.bumptech.glide.load.p283p.C3753e;
import com.bumptech.glide.load.p283p.C3758f;
import com.bumptech.glide.load.p283p.C3766g;
import com.bumptech.glide.load.p283p.C3773k;
import com.bumptech.glide.load.p283p.C3792s;
import com.bumptech.glide.load.p283p.C3797t;
import com.bumptech.glide.load.p283p.C3798u;
import com.bumptech.glide.load.p283p.C3802v;
import com.bumptech.glide.load.p283p.C3805w;
import com.bumptech.glide.load.p283p.C3810x;
import com.bumptech.glide.load.p283p.p284y.C3812a;
import com.bumptech.glide.load.p283p.p284y.C3814b;
import com.bumptech.glide.load.p283p.p284y.C3816c;
import com.bumptech.glide.load.p283p.p284y.C3818d;
import com.bumptech.glide.load.p283p.p284y.C3823e;
import com.bumptech.glide.load.p285q.p286d.C3830a;
import com.bumptech.glide.load.p285q.p286d.C3833b;
import com.bumptech.glide.load.p285q.p286d.C3834b0;
import com.bumptech.glide.load.p285q.p286d.C3836c;
import com.bumptech.glide.load.p285q.p286d.C3837c0;
import com.bumptech.glide.load.p285q.p286d.C3850g;
import com.bumptech.glide.load.p285q.p286d.C3851h;
import com.bumptech.glide.load.p285q.p286d.C3855l;
import com.bumptech.glide.load.p285q.p286d.C3869n;
import com.bumptech.glide.load.p285q.p286d.C3875q;
import com.bumptech.glide.load.p285q.p286d.C3881u;
import com.bumptech.glide.load.p285q.p286d.C3883w;
import com.bumptech.glide.load.p285q.p286d.C3886y;
import com.bumptech.glide.load.p285q.p286d.C3887z;
import com.bumptech.glide.load.p285q.p287e.C3889a;
import com.bumptech.glide.load.p285q.p288f.C3896e;
import com.bumptech.glide.load.p285q.p288f.C3897f;
import com.bumptech.glide.load.p285q.p289g.C3898a;
import com.bumptech.glide.load.p285q.p290h.C3900a;
import com.bumptech.glide.load.p285q.p290h.C3904c;
import com.bumptech.glide.load.p285q.p290h.C3906d;
import com.bumptech.glide.load.p285q.p290h.C3914h;
import com.bumptech.glide.load.p285q.p290h.C3916j;
import com.bumptech.glide.load.p285q.p291i.C3917a;
import com.bumptech.glide.load.p285q.p291i.C3918b;
import com.bumptech.glide.load.p285q.p291i.C3919c;
import com.bumptech.glide.load.p285q.p291i.C3920d;
import com.bumptech.glide.manager.AbstractC3931d;
import com.bumptech.glide.manager.C3945p;
import com.bumptech.glide.p293o.AbstractC3960a;
import com.bumptech.glide.p294p.AbstractC3967b;
import com.bumptech.glide.p294p.C3969d;
import com.bumptech.glide.p296r.AbstractC3984e;
import com.bumptech.glide.p296r.C3985f;
import com.bumptech.glide.p296r.p297j.AbstractC3999i;
import com.bumptech.glide.p296r.p297j.C3995f;
import com.bumptech.glide.p300t.C4029j;
import com.bumptech.glide.p300t.C4030k;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.bumptech.glide.c */
/* loaded from: classes.dex */
public class ComponentCallbacks2C3509c implements ComponentCallbacks2 {

    /* renamed from: a */
    private static volatile ComponentCallbacks2C3509c f14014a;

    /* renamed from: b */
    private static volatile boolean f14015b;

    /* renamed from: c */
    private final C3706k f14016c;

    /* renamed from: d */
    private final AbstractC3632e f14017d;

    /* renamed from: e */
    private final AbstractC3664h f14018e;

    /* renamed from: f */
    private final C3517e f14019f;

    /* renamed from: g */
    private final C3557j f14020g;

    /* renamed from: h */
    private final AbstractC3627b f14021h;

    /* renamed from: i */
    private final C3945p f14022i;

    /* renamed from: j */
    private final AbstractC3931d f14023j;

    /* renamed from: l */
    private final AbstractC3510a f14025l;

    /* renamed from: k */
    private final List<ComponentCallbacks2C3565l> f14024k = new ArrayList();

    /* renamed from: m */
    private EnumC3520g f14026m = EnumC3520g.NORMAL;

    /* renamed from: com.bumptech.glide.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC3510a {
        /* renamed from: a */
        C3985f mo15073a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1, types: [com.bumptech.glide.load.q.d.h] */
    public ComponentCallbacks2C3509c(Context context, C3706k c3706k, AbstractC3664h abstractC3664h, AbstractC3632e abstractC3632e, AbstractC3627b abstractC3627b, C3945p c3945p, AbstractC3931d abstractC3931d, int i, AbstractC3510a abstractC3510a, Map<Class<?>, AbstractC3925m<?, ?>> map, List<AbstractC3984e<Object>> list, C3518f c3518f) {
        AbstractC3617l c3887z;
        C3850g c3850g;
        this.f14016c = c3706k;
        this.f14017d = abstractC3632e;
        this.f14021h = abstractC3627b;
        this.f14018e = abstractC3664h;
        this.f14022i = c3945p;
        this.f14023j = abstractC3931d;
        this.f14025l = abstractC3510a;
        Resources resources = context.getResources();
        C3557j c3557j = new C3557j();
        this.f14020g = c3557j;
        c3557j.m14934s(new C3855l());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 27) {
            c3557j.m14934s(new C3875q());
        }
        List<ImageHeaderParser> m14946g = c3557j.m14946g();
        C3900a c3900a = new C3900a(context, m14946g, abstractC3632e, abstractC3627b);
        AbstractC3617l<ParcelFileDescriptor, Bitmap> m14430h = C3837c0.m14430h(abstractC3632e);
        C3869n c3869n = new C3869n(c3557j.m14946g(), resources.getDisplayMetrics(), abstractC3632e, abstractC3627b);
        if (!c3518f.m15063a(C3511d.C3514c.class) || i2 < 28) {
            C3850g c3850g2 = new C3850g(c3869n);
            c3887z = new C3887z(c3869n, abstractC3627b);
            c3850g = c3850g2;
        } else {
            c3887z = new C3881u();
            c3850g = new C3851h();
        }
        C3896e c3896e = new C3896e(context);
        C3792s.C3795c c3795c = new C3792s.C3795c(resources);
        C3792s.C3796d c3796d = new C3792s.C3796d(resources);
        C3792s.C3794b c3794b = new C3792s.C3794b(resources);
        C3792s.C3793a c3793a = new C3792s.C3793a(resources);
        C3836c c3836c = new C3836c(abstractC3627b);
        C3917a c3917a = new C3917a();
        C3920d c3920d = new C3920d();
        ContentResolver contentResolver = context.getContentResolver();
        c3557j.m14952a(ByteBuffer.class, new C3749c()).m14952a(InputStream.class, new C3797t(abstractC3627b)).m14948e("Bitmap", ByteBuffer.class, Bitmap.class, c3850g).m14948e("Bitmap", InputStream.class, Bitmap.class, c3887z);
        if (ParcelFileDescriptorRewinder.m14904c()) {
            c3557j.m14948e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new C3883w(c3869n));
        }
        c3557j.m14948e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, m14430h).m14948e("Bitmap", AssetFileDescriptor.class, Bitmap.class, C3837c0.m14435c(abstractC3632e)).m14949d(Bitmap.class, Bitmap.class, C3802v.C3803a.m14480a()).m14948e("Bitmap", Bitmap.class, Bitmap.class, new C3834b0()).m14951b(Bitmap.class, c3836c).m14948e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C3830a(resources, c3850g)).m14948e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C3830a(resources, c3887z)).m14948e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C3830a(resources, m14430h)).m14951b(BitmapDrawable.class, new C3833b(abstractC3632e, c3836c)).m14948e("Gif", InputStream.class, C3904c.class, new C3916j(m14946g, c3900a, abstractC3627b)).m14948e("Gif", ByteBuffer.class, C3904c.class, c3900a).m14951b(C3904c.class, new C3906d()).m14949d(AbstractC3960a.class, AbstractC3960a.class, C3802v.C3803a.m14480a()).m14948e("Bitmap", AbstractC3960a.class, Bitmap.class, new C3914h(abstractC3632e)).m14950c(Uri.class, Drawable.class, c3896e).m14950c(Uri.class, Bitmap.class, new C3886y(c3896e, abstractC3632e)).m14933t(new C3889a.C3890a()).m14949d(File.class, ByteBuffer.class, new C3750d.C3752b()).m14949d(File.class, InputStream.class, new C3758f.C3764e()).m14950c(File.class, File.class, new C3898a()).m14949d(File.class, ParcelFileDescriptor.class, new C3758f.C3760b()).m14949d(File.class, File.class, C3802v.C3803a.m14480a()).m14933t(new C3589k.C3590a(abstractC3627b));
        if (ParcelFileDescriptorRewinder.m14904c()) {
            c3557j.m14933t(new ParcelFileDescriptorRewinder.C3572a());
        }
        Class cls = Integer.TYPE;
        c3557j.m14949d(cls, InputStream.class, c3795c).m14949d(cls, ParcelFileDescriptor.class, c3794b).m14949d(Integer.class, InputStream.class, c3795c).m14949d(Integer.class, ParcelFileDescriptor.class, c3794b).m14949d(Integer.class, Uri.class, c3796d).m14949d(cls, AssetFileDescriptor.class, c3793a).m14949d(Integer.class, AssetFileDescriptor.class, c3793a).m14949d(cls, Uri.class, c3796d).m14949d(String.class, InputStream.class, new C3753e.C3756c()).m14949d(Uri.class, InputStream.class, new C3753e.C3756c()).m14949d(String.class, InputStream.class, new C3798u.C3801c()).m14949d(String.class, ParcelFileDescriptor.class, new C3798u.C3800b()).m14949d(String.class, AssetFileDescriptor.class, new C3798u.C3799a()).m14949d(Uri.class, InputStream.class, new C3738a.C3741c(context.getAssets())).m14949d(Uri.class, ParcelFileDescriptor.class, new C3738a.C3740b(context.getAssets())).m14949d(Uri.class, InputStream.class, new C3814b.C3815a(context)).m14949d(Uri.class, InputStream.class, new C3816c.C3817a(context));
        if (i2 >= 29) {
            c3557j.m14949d(Uri.class, InputStream.class, new C3818d.C3821c(context));
            c3557j.m14949d(Uri.class, ParcelFileDescriptor.class, new C3818d.C3820b(context));
        }
        c3557j.m14949d(Uri.class, InputStream.class, new C3805w.C3809d(contentResolver)).m14949d(Uri.class, ParcelFileDescriptor.class, new C3805w.C3807b(contentResolver)).m14949d(Uri.class, AssetFileDescriptor.class, new C3805w.C3806a(contentResolver)).m14949d(Uri.class, InputStream.class, new C3810x.C3811a()).m14949d(URL.class, InputStream.class, new C3823e.C3824a()).m14949d(Uri.class, File.class, new C3773k.C3774a(context)).m14949d(C3766g.class, InputStream.class, new C3812a.C3813a()).m14949d(byte[].class, ByteBuffer.class, new C3742b.C3743a()).m14949d(byte[].class, InputStream.class, new C3742b.C3747d()).m14949d(Uri.class, Uri.class, C3802v.C3803a.m14480a()).m14949d(Drawable.class, Drawable.class, C3802v.C3803a.m14480a()).m14950c(Drawable.class, Drawable.class, new C3897f()).m14932u(Bitmap.class, BitmapDrawable.class, new C3918b(resources)).m14932u(Bitmap.class, byte[].class, c3917a).m14932u(Drawable.class, byte[].class, new C3919c(abstractC3632e, c3917a, c3920d)).m14932u(C3904c.class, byte[].class, c3920d);
        if (i2 >= 23) {
            AbstractC3617l<ByteBuffer, Bitmap> m14434d = C3837c0.m14434d(abstractC3632e);
            c3557j.m14950c(ByteBuffer.class, Bitmap.class, m14434d);
            c3557j.m14950c(ByteBuffer.class, BitmapDrawable.class, new C3830a(resources, m14434d));
        }
        this.f14019f = new C3517e(context, abstractC3627b, c3557j, new C3995f(), abstractC3510a, map, list, c3706k, c3518f, i);
    }

    /* renamed from: a */
    private static void m15103a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (!f14015b) {
            f14015b = true;
            m15090n(context, generatedAppGlideModule);
            f14015b = false;
            return;
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    /* renamed from: d */
    public static ComponentCallbacks2C3509c m15100d(Context context) {
        if (f14014a == null) {
            GeneratedAppGlideModule m15099e = m15099e(context.getApplicationContext());
            synchronized (ComponentCallbacks2C3509c.class) {
                if (f14014a == null) {
                    m15103a(context, m15099e);
                }
            }
        }
        return f14014a;
    }

    /* renamed from: e */
    private static GeneratedAppGlideModule m15099e(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e) {
            e = e;
            m15086r(e);
            return null;
        } catch (InstantiationException e2) {
            e = e2;
            m15086r(e);
            return null;
        } catch (NoSuchMethodException e3) {
            e = e3;
            m15086r(e);
            return null;
        } catch (InvocationTargetException e4) {
            e = e4;
            m15086r(e);
            return null;
        }
    }

    /* renamed from: m */
    private static C3945p m15091m(Context context) {
        C4029j.m13871e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m15100d(context).m15092l();
    }

    /* renamed from: n */
    private static void m15090n(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        m15089o(context, new C3511d(), generatedAppGlideModule);
    }

    /* renamed from: o */
    private static void m15089o(Context context, C3511d c3511d, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<AbstractC3967b> emptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.mo8464c()) {
            emptyList = new C3969d(applicationContext).m14063a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.mo15106d().isEmpty()) {
            Set<Class<?>> mo15106d = generatedAppGlideModule.mo15106d();
            Iterator<AbstractC3967b> it = emptyList.iterator();
            while (it.hasNext()) {
                AbstractC3967b next = it.next();
                if (mo15106d.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<AbstractC3967b> it2 = emptyList.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        c3511d.m15074g(generatedAppGlideModule != null ? generatedAppGlideModule.mo15105e() : null);
        for (AbstractC3967b abstractC3967b : emptyList) {
            abstractC3967b.mo14065a(applicationContext, c3511d);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo8465b(applicationContext, c3511d);
        }
        ComponentCallbacks2C3509c m15080a = c3511d.m15080a(applicationContext);
        for (AbstractC3967b abstractC3967b2 : emptyList) {
            try {
                abstractC3967b2.mo14064b(applicationContext, m15080a, m15080a.f14020g);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + abstractC3967b2.getClass().getName(), e);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo8466a(applicationContext, m15080a, m15080a.f14020g);
        }
        applicationContext.registerComponentCallbacks(m15080a);
        f14014a = m15080a;
    }

    /* renamed from: r */
    private static void m15086r(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* renamed from: u */
    public static ComponentCallbacks2C3565l m15083u(Context context) {
        return m15091m(context).m14191l(context);
    }

    /* renamed from: v */
    public static ComponentCallbacks2C3565l m15082v(View view) {
        return m15091m(view.getContext()).m14190m(view);
    }

    /* renamed from: w */
    public static ComponentCallbacks2C3565l m15081w(FragmentActivity fragmentActivity) {
        return m15091m(fragmentActivity).m14188o(fragmentActivity);
    }

    /* renamed from: b */
    public void m15102b() {
        C4030k.m13870a();
        this.f14016c.m14636e();
    }

    /* renamed from: c */
    public void m15101c() {
        C4030k.m13869b();
        this.f14018e.m14735b();
        this.f14017d.mo14781b();
        this.f14021h.mo14800b();
    }

    /* renamed from: f */
    public AbstractC3627b m15098f() {
        return this.f14021h;
    }

    /* renamed from: g */
    public AbstractC3632e m15097g() {
        return this.f14017d;
    }

    /* renamed from: h */
    public AbstractC3931d m15096h() {
        return this.f14023j;
    }

    /* renamed from: i */
    public Context m15095i() {
        return this.f14019f.getBaseContext();
    }

    /* renamed from: j */
    public C3517e m15094j() {
        return this.f14019f;
    }

    /* renamed from: k */
    public C3557j m15093k() {
        return this.f14020g;
    }

    /* renamed from: l */
    public C3945p m15092l() {
        return this.f14022i;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        m15101c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        m15085s(i);
    }

    /* renamed from: p */
    public void m15088p(ComponentCallbacks2C3565l componentCallbacks2C3565l) {
        synchronized (this.f14024k) {
            if (this.f14024k.contains(componentCallbacks2C3565l)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            this.f14024k.add(componentCallbacks2C3565l);
        }
    }

    /* renamed from: q */
    public boolean m15087q(AbstractC3999i<?> abstractC3999i) {
        synchronized (this.f14024k) {
            for (ComponentCallbacks2C3565l componentCallbacks2C3565l : this.f14024k) {
                if (componentCallbacks2C3565l.m14913F(abstractC3999i)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: s */
    public void m15085s(int i) {
        C4030k.m13869b();
        synchronized (this.f14024k) {
            for (ComponentCallbacks2C3565l componentCallbacks2C3565l : this.f14024k) {
                componentCallbacks2C3565l.onTrimMemory(i);
            }
        }
        this.f14018e.mo14736a(i);
        this.f14017d.mo14782a(i);
        this.f14021h.mo14801a(i);
    }

    /* renamed from: t */
    public void m15084t(ComponentCallbacks2C3565l componentCallbacks2C3565l) {
        synchronized (this.f14024k) {
            if (!this.f14024k.contains(componentCallbacks2C3565l)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            this.f14024k.remove(componentCallbacks2C3565l);
        }
    }
}
