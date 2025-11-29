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
import com.bumptech.glide.C3438d;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C3516k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.p274o.C3633k;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.load.p274o.p276b0.AbstractC3591h;
import com.bumptech.glide.load.p278p.C3665a;
import com.bumptech.glide.load.p278p.C3669b;
import com.bumptech.glide.load.p278p.C3676c;
import com.bumptech.glide.load.p278p.C3677d;
import com.bumptech.glide.load.p278p.C3680e;
import com.bumptech.glide.load.p278p.C3685f;
import com.bumptech.glide.load.p278p.C3693g;
import com.bumptech.glide.load.p278p.C3700k;
import com.bumptech.glide.load.p278p.C3719s;
import com.bumptech.glide.load.p278p.C3724t;
import com.bumptech.glide.load.p278p.C3725u;
import com.bumptech.glide.load.p278p.C3729v;
import com.bumptech.glide.load.p278p.C3732w;
import com.bumptech.glide.load.p278p.C3737x;
import com.bumptech.glide.load.p278p.p279y.C3739a;
import com.bumptech.glide.load.p278p.p279y.C3741b;
import com.bumptech.glide.load.p278p.p279y.C3743c;
import com.bumptech.glide.load.p278p.p279y.C3745d;
import com.bumptech.glide.load.p278p.p279y.C3750e;
import com.bumptech.glide.load.p280q.p281d.C3757a;
import com.bumptech.glide.load.p280q.p281d.C3760b;
import com.bumptech.glide.load.p280q.p281d.C3761b0;
import com.bumptech.glide.load.p280q.p281d.C3763c;
import com.bumptech.glide.load.p280q.p281d.C3764c0;
import com.bumptech.glide.load.p280q.p281d.C3777g;
import com.bumptech.glide.load.p280q.p281d.C3778h;
import com.bumptech.glide.load.p280q.p281d.C3782l;
import com.bumptech.glide.load.p280q.p281d.C3796n;
import com.bumptech.glide.load.p280q.p281d.C3802q;
import com.bumptech.glide.load.p280q.p281d.C3808u;
import com.bumptech.glide.load.p280q.p281d.C3810w;
import com.bumptech.glide.load.p280q.p281d.C3813y;
import com.bumptech.glide.load.p280q.p281d.C3814z;
import com.bumptech.glide.load.p280q.p282e.C3816a;
import com.bumptech.glide.load.p280q.p283f.C3823e;
import com.bumptech.glide.load.p280q.p283f.C3824f;
import com.bumptech.glide.load.p280q.p284g.C3825a;
import com.bumptech.glide.load.p280q.p285h.C3827a;
import com.bumptech.glide.load.p280q.p285h.C3831c;
import com.bumptech.glide.load.p280q.p285h.C3833d;
import com.bumptech.glide.load.p280q.p285h.C3841h;
import com.bumptech.glide.load.p280q.p285h.C3843j;
import com.bumptech.glide.load.p280q.p286i.C3844a;
import com.bumptech.glide.load.p280q.p286i.C3845b;
import com.bumptech.glide.load.p280q.p286i.C3846c;
import com.bumptech.glide.load.p280q.p286i.C3847d;
import com.bumptech.glide.manager.AbstractC3858d;
import com.bumptech.glide.manager.C3872p;
import com.bumptech.glide.p288o.AbstractC3887a;
import com.bumptech.glide.p289p.AbstractC3894b;
import com.bumptech.glide.p289p.C3896d;
import com.bumptech.glide.p291r.AbstractC3911e;
import com.bumptech.glide.p291r.C3912f;
import com.bumptech.glide.p291r.p292j.AbstractC3926i;
import com.bumptech.glide.p291r.p292j.C3922f;
import com.bumptech.glide.p295t.C3956j;
import com.bumptech.glide.p295t.C3957k;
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
public class ComponentCallbacks2C3436c implements ComponentCallbacks2 {

    /* renamed from: a */
    private static volatile ComponentCallbacks2C3436c f13841a;

    /* renamed from: b */
    private static volatile boolean f13842b;

    /* renamed from: c */
    private final C3633k f13843c;

    /* renamed from: d */
    private final AbstractC3559e f13844d;

    /* renamed from: e */
    private final AbstractC3591h f13845e;

    /* renamed from: f */
    private final C3444e f13846f;

    /* renamed from: g */
    private final C3484j f13847g;

    /* renamed from: h */
    private final AbstractC3554b f13848h;

    /* renamed from: i */
    private final C3872p f13849i;

    /* renamed from: j */
    private final AbstractC3858d f13850j;

    /* renamed from: l */
    private final AbstractC3437a f13852l;

    /* renamed from: k */
    private final List<ComponentCallbacks2C3492l> f13851k = new ArrayList();

    /* renamed from: m */
    private EnumC3447g f13853m = EnumC3447g.NORMAL;

    /* renamed from: com.bumptech.glide.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC3437a {
        /* renamed from: a */
        C3912f mo14162a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1, types: [com.bumptech.glide.load.q.d.h] */
    public ComponentCallbacks2C3436c(Context context, C3633k c3633k, AbstractC3591h abstractC3591h, AbstractC3559e abstractC3559e, AbstractC3554b abstractC3554b, C3872p c3872p, AbstractC3858d abstractC3858d, int i, AbstractC3437a abstractC3437a, Map<Class<?>, AbstractC3852m<?, ?>> map, List<AbstractC3911e<Object>> list, C3445f c3445f) {
        AbstractC3544l c3814z;
        C3777g c3777g;
        this.f13843c = c3633k;
        this.f13844d = abstractC3559e;
        this.f13848h = abstractC3554b;
        this.f13845e = abstractC3591h;
        this.f13849i = c3872p;
        this.f13850j = abstractC3858d;
        this.f13852l = abstractC3437a;
        Resources resources = context.getResources();
        C3484j c3484j = new C3484j();
        this.f13847g = c3484j;
        c3484j.m14023s(new C3782l());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 27) {
            c3484j.m14023s(new C3802q());
        }
        List<ImageHeaderParser> m14035g = c3484j.m14035g();
        C3827a c3827a = new C3827a(context, m14035g, abstractC3559e, abstractC3554b);
        AbstractC3544l<ParcelFileDescriptor, Bitmap> m13519h = C3764c0.m13519h(abstractC3559e);
        C3796n c3796n = new C3796n(c3484j.m14035g(), resources.getDisplayMetrics(), abstractC3559e, abstractC3554b);
        if (!c3445f.m14152a(C3438d.C3441c.class) || i2 < 28) {
            C3777g c3777g2 = new C3777g(c3796n);
            c3814z = new C3814z(c3796n, abstractC3554b);
            c3777g = c3777g2;
        } else {
            c3814z = new C3808u();
            c3777g = new C3778h();
        }
        C3823e c3823e = new C3823e(context);
        C3719s.C3722c c3722c = new C3719s.C3722c(resources);
        C3719s.C3723d c3723d = new C3719s.C3723d(resources);
        C3719s.C3721b c3721b = new C3719s.C3721b(resources);
        C3719s.C3720a c3720a = new C3719s.C3720a(resources);
        C3763c c3763c = new C3763c(abstractC3554b);
        C3844a c3844a = new C3844a();
        C3847d c3847d = new C3847d();
        ContentResolver contentResolver = context.getContentResolver();
        c3484j.m14041a(ByteBuffer.class, new C3676c()).m14041a(InputStream.class, new C3724t(abstractC3554b)).m14037e("Bitmap", ByteBuffer.class, Bitmap.class, c3777g).m14037e("Bitmap", InputStream.class, Bitmap.class, c3814z);
        if (ParcelFileDescriptorRewinder.m13993c()) {
            c3484j.m14037e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new C3810w(c3796n));
        }
        c3484j.m14037e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, m13519h).m14037e("Bitmap", AssetFileDescriptor.class, Bitmap.class, C3764c0.m13524c(abstractC3559e)).m14038d(Bitmap.class, Bitmap.class, C3729v.C3730a.m13569a()).m14037e("Bitmap", Bitmap.class, Bitmap.class, new C3761b0()).m14040b(Bitmap.class, c3763c).m14037e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C3757a(resources, c3777g)).m14037e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C3757a(resources, c3814z)).m14037e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C3757a(resources, m13519h)).m14040b(BitmapDrawable.class, new C3760b(abstractC3559e, c3763c)).m14037e("Gif", InputStream.class, C3831c.class, new C3843j(m14035g, c3827a, abstractC3554b)).m14037e("Gif", ByteBuffer.class, C3831c.class, c3827a).m14040b(C3831c.class, new C3833d()).m14038d(AbstractC3887a.class, AbstractC3887a.class, C3729v.C3730a.m13569a()).m14037e("Bitmap", AbstractC3887a.class, Bitmap.class, new C3841h(abstractC3559e)).m14039c(Uri.class, Drawable.class, c3823e).m14039c(Uri.class, Bitmap.class, new C3813y(c3823e, abstractC3559e)).m14022t(new C3816a.C3817a()).m14038d(File.class, ByteBuffer.class, new C3677d.C3679b()).m14038d(File.class, InputStream.class, new C3685f.C3691e()).m14039c(File.class, File.class, new C3825a()).m14038d(File.class, ParcelFileDescriptor.class, new C3685f.C3687b()).m14038d(File.class, File.class, C3729v.C3730a.m13569a()).m14022t(new C3516k.C3517a(abstractC3554b));
        if (ParcelFileDescriptorRewinder.m13993c()) {
            c3484j.m14022t(new ParcelFileDescriptorRewinder.C3499a());
        }
        Class cls = Integer.TYPE;
        c3484j.m14038d(cls, InputStream.class, c3722c).m14038d(cls, ParcelFileDescriptor.class, c3721b).m14038d(Integer.class, InputStream.class, c3722c).m14038d(Integer.class, ParcelFileDescriptor.class, c3721b).m14038d(Integer.class, Uri.class, c3723d).m14038d(cls, AssetFileDescriptor.class, c3720a).m14038d(Integer.class, AssetFileDescriptor.class, c3720a).m14038d(cls, Uri.class, c3723d).m14038d(String.class, InputStream.class, new C3680e.C3683c()).m14038d(Uri.class, InputStream.class, new C3680e.C3683c()).m14038d(String.class, InputStream.class, new C3725u.C3728c()).m14038d(String.class, ParcelFileDescriptor.class, new C3725u.C3727b()).m14038d(String.class, AssetFileDescriptor.class, new C3725u.C3726a()).m14038d(Uri.class, InputStream.class, new C3665a.C3668c(context.getAssets())).m14038d(Uri.class, ParcelFileDescriptor.class, new C3665a.C3667b(context.getAssets())).m14038d(Uri.class, InputStream.class, new C3741b.C3742a(context)).m14038d(Uri.class, InputStream.class, new C3743c.C3744a(context));
        if (i2 >= 29) {
            c3484j.m14038d(Uri.class, InputStream.class, new C3745d.C3748c(context));
            c3484j.m14038d(Uri.class, ParcelFileDescriptor.class, new C3745d.C3747b(context));
        }
        c3484j.m14038d(Uri.class, InputStream.class, new C3732w.C3736d(contentResolver)).m14038d(Uri.class, ParcelFileDescriptor.class, new C3732w.C3734b(contentResolver)).m14038d(Uri.class, AssetFileDescriptor.class, new C3732w.C3733a(contentResolver)).m14038d(Uri.class, InputStream.class, new C3737x.C3738a()).m14038d(URL.class, InputStream.class, new C3750e.C3751a()).m14038d(Uri.class, File.class, new C3700k.C3701a(context)).m14038d(C3693g.class, InputStream.class, new C3739a.C3740a()).m14038d(byte[].class, ByteBuffer.class, new C3669b.C3670a()).m14038d(byte[].class, InputStream.class, new C3669b.C3674d()).m14038d(Uri.class, Uri.class, C3729v.C3730a.m13569a()).m14038d(Drawable.class, Drawable.class, C3729v.C3730a.m13569a()).m14039c(Drawable.class, Drawable.class, new C3824f()).m14021u(Bitmap.class, BitmapDrawable.class, new C3845b(resources)).m14021u(Bitmap.class, byte[].class, c3844a).m14021u(Drawable.class, byte[].class, new C3846c(abstractC3559e, c3844a, c3847d)).m14021u(C3831c.class, byte[].class, c3847d);
        if (i2 >= 23) {
            AbstractC3544l<ByteBuffer, Bitmap> m13523d = C3764c0.m13523d(abstractC3559e);
            c3484j.m14039c(ByteBuffer.class, Bitmap.class, m13523d);
            c3484j.m14039c(ByteBuffer.class, BitmapDrawable.class, new C3757a(resources, m13523d));
        }
        this.f13846f = new C3444e(context, abstractC3554b, c3484j, new C3922f(), abstractC3437a, map, list, c3633k, c3445f, i);
    }

    /* renamed from: a */
    private static void m14192a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (!f13842b) {
            f13842b = true;
            m14179n(context, generatedAppGlideModule);
            f13842b = false;
            return;
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    /* renamed from: d */
    public static ComponentCallbacks2C3436c m14189d(Context context) {
        if (f13841a == null) {
            GeneratedAppGlideModule m14188e = m14188e(context.getApplicationContext());
            synchronized (ComponentCallbacks2C3436c.class) {
                if (f13841a == null) {
                    m14192a(context, m14188e);
                }
            }
        }
        return f13841a;
    }

    /* renamed from: e */
    private static GeneratedAppGlideModule m14188e(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e) {
            e = e;
            m14175r(e);
            return null;
        } catch (InstantiationException e2) {
            e = e2;
            m14175r(e);
            return null;
        } catch (NoSuchMethodException e3) {
            e = e3;
            m14175r(e);
            return null;
        } catch (InvocationTargetException e4) {
            e = e4;
            m14175r(e);
            return null;
        }
    }

    /* renamed from: m */
    private static C3872p m14180m(Context context) {
        C3956j.m12960e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m14189d(context).m14181l();
    }

    /* renamed from: n */
    private static void m14179n(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        m14178o(context, new C3438d(), generatedAppGlideModule);
    }

    /* renamed from: o */
    private static void m14178o(Context context, C3438d c3438d, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<AbstractC3894b> emptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.mo7648c()) {
            emptyList = new C3896d(applicationContext).m13152a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.mo14195d().isEmpty()) {
            Set<Class<?>> mo14195d = generatedAppGlideModule.mo14195d();
            Iterator<AbstractC3894b> it = emptyList.iterator();
            while (it.hasNext()) {
                AbstractC3894b next = it.next();
                if (mo14195d.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<AbstractC3894b> it2 = emptyList.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        c3438d.m14163g(generatedAppGlideModule != null ? generatedAppGlideModule.mo14194e() : null);
        for (AbstractC3894b abstractC3894b : emptyList) {
            abstractC3894b.mo13154a(applicationContext, c3438d);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo7649b(applicationContext, c3438d);
        }
        ComponentCallbacks2C3436c m14169a = c3438d.m14169a(applicationContext);
        for (AbstractC3894b abstractC3894b2 : emptyList) {
            try {
                abstractC3894b2.mo13153b(applicationContext, m14169a, m14169a.f13847g);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + abstractC3894b2.getClass().getName(), e);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo7650a(applicationContext, m14169a, m14169a.f13847g);
        }
        applicationContext.registerComponentCallbacks(m14169a);
        f13841a = m14169a;
    }

    /* renamed from: r */
    private static void m14175r(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* renamed from: u */
    public static ComponentCallbacks2C3492l m14172u(Context context) {
        return m14180m(context).m13280l(context);
    }

    /* renamed from: v */
    public static ComponentCallbacks2C3492l m14171v(View view) {
        return m14180m(view.getContext()).m13279m(view);
    }

    /* renamed from: w */
    public static ComponentCallbacks2C3492l m14170w(FragmentActivity fragmentActivity) {
        return m14180m(fragmentActivity).m13277o(fragmentActivity);
    }

    /* renamed from: b */
    public void m14191b() {
        C3957k.m12959a();
        this.f13843c.m13725e();
    }

    /* renamed from: c */
    public void m14190c() {
        C3957k.m12958b();
        this.f13845e.m13824b();
        this.f13844d.mo13870b();
        this.f13848h.mo13889b();
    }

    /* renamed from: f */
    public AbstractC3554b m14187f() {
        return this.f13848h;
    }

    /* renamed from: g */
    public AbstractC3559e m14186g() {
        return this.f13844d;
    }

    /* renamed from: h */
    public AbstractC3858d m14185h() {
        return this.f13850j;
    }

    /* renamed from: i */
    public Context m14184i() {
        return this.f13846f.getBaseContext();
    }

    /* renamed from: j */
    public C3444e m14183j() {
        return this.f13846f;
    }

    /* renamed from: k */
    public C3484j m14182k() {
        return this.f13847g;
    }

    /* renamed from: l */
    public C3872p m14181l() {
        return this.f13849i;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        m14190c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        m14174s(i);
    }

    /* renamed from: p */
    public void m14177p(ComponentCallbacks2C3492l componentCallbacks2C3492l) {
        synchronized (this.f13851k) {
            if (this.f13851k.contains(componentCallbacks2C3492l)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            this.f13851k.add(componentCallbacks2C3492l);
        }
    }

    /* renamed from: q */
    public boolean m14176q(AbstractC3926i<?> abstractC3926i) {
        synchronized (this.f13851k) {
            for (ComponentCallbacks2C3492l componentCallbacks2C3492l : this.f13851k) {
                if (componentCallbacks2C3492l.m14002E(abstractC3926i)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: s */
    public void m14174s(int i) {
        C3957k.m12958b();
        synchronized (this.f13851k) {
            for (ComponentCallbacks2C3492l componentCallbacks2C3492l : this.f13851k) {
                componentCallbacks2C3492l.onTrimMemory(i);
            }
        }
        this.f13845e.mo13825a(i);
        this.f13844d.mo13871a(i);
        this.f13848h.mo13890a(i);
    }

    /* renamed from: t */
    public void m14173t(ComponentCallbacks2C3492l componentCallbacks2C3492l) {
        synchronized (this.f13851k) {
            if (!this.f13851k.contains(componentCallbacks2C3492l)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            this.f13851k.remove(componentCallbacks2C3492l);
        }
    }
}
