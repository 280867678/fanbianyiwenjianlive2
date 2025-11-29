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
import com.bumptech.glide.C3420d;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C3498k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.p275o.C3615k;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.load.p275o.p277b0.AbstractC3573h;
import com.bumptech.glide.load.p279p.C3647a;
import com.bumptech.glide.load.p279p.C3651b;
import com.bumptech.glide.load.p279p.C3658c;
import com.bumptech.glide.load.p279p.C3659d;
import com.bumptech.glide.load.p279p.C3662e;
import com.bumptech.glide.load.p279p.C3667f;
import com.bumptech.glide.load.p279p.C3675g;
import com.bumptech.glide.load.p279p.C3682k;
import com.bumptech.glide.load.p279p.C3701s;
import com.bumptech.glide.load.p279p.C3706t;
import com.bumptech.glide.load.p279p.C3707u;
import com.bumptech.glide.load.p279p.C3711v;
import com.bumptech.glide.load.p279p.C3714w;
import com.bumptech.glide.load.p279p.C3719x;
import com.bumptech.glide.load.p279p.p280y.C3721a;
import com.bumptech.glide.load.p279p.p280y.C3723b;
import com.bumptech.glide.load.p279p.p280y.C3725c;
import com.bumptech.glide.load.p279p.p280y.C3727d;
import com.bumptech.glide.load.p279p.p280y.C3732e;
import com.bumptech.glide.load.p281q.p282d.C3739a;
import com.bumptech.glide.load.p281q.p282d.C3742b;
import com.bumptech.glide.load.p281q.p282d.C3743b0;
import com.bumptech.glide.load.p281q.p282d.C3745c;
import com.bumptech.glide.load.p281q.p282d.C3746c0;
import com.bumptech.glide.load.p281q.p282d.C3759g;
import com.bumptech.glide.load.p281q.p282d.C3760h;
import com.bumptech.glide.load.p281q.p282d.C3764l;
import com.bumptech.glide.load.p281q.p282d.C3778n;
import com.bumptech.glide.load.p281q.p282d.C3784q;
import com.bumptech.glide.load.p281q.p282d.C3790u;
import com.bumptech.glide.load.p281q.p282d.C3792w;
import com.bumptech.glide.load.p281q.p282d.C3795y;
import com.bumptech.glide.load.p281q.p282d.C3796z;
import com.bumptech.glide.load.p281q.p283e.C3798a;
import com.bumptech.glide.load.p281q.p284f.C3805e;
import com.bumptech.glide.load.p281q.p284f.C3806f;
import com.bumptech.glide.load.p281q.p285g.C3807a;
import com.bumptech.glide.load.p281q.p286h.C3809a;
import com.bumptech.glide.load.p281q.p286h.C3813c;
import com.bumptech.glide.load.p281q.p286h.C3815d;
import com.bumptech.glide.load.p281q.p286h.C3823h;
import com.bumptech.glide.load.p281q.p286h.C3825j;
import com.bumptech.glide.load.p281q.p287i.C3826a;
import com.bumptech.glide.load.p281q.p287i.C3827b;
import com.bumptech.glide.load.p281q.p287i.C3828c;
import com.bumptech.glide.load.p281q.p287i.C3829d;
import com.bumptech.glide.manager.AbstractC3840d;
import com.bumptech.glide.manager.C3854p;
import com.bumptech.glide.p289o.AbstractC3869a;
import com.bumptech.glide.p290p.AbstractC3876b;
import com.bumptech.glide.p290p.C3878d;
import com.bumptech.glide.p292r.AbstractC3893e;
import com.bumptech.glide.p292r.C3894f;
import com.bumptech.glide.p292r.p293j.AbstractC3908i;
import com.bumptech.glide.p292r.p293j.C3904f;
import com.bumptech.glide.p296t.C3938j;
import com.bumptech.glide.p296t.C3939k;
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
public class ComponentCallbacks2C3418c implements ComponentCallbacks2 {

    /* renamed from: a */
    private static volatile ComponentCallbacks2C3418c f13835a;

    /* renamed from: b */
    private static volatile boolean f13836b;

    /* renamed from: c */
    private final C3615k f13837c;

    /* renamed from: d */
    private final AbstractC3541e f13838d;

    /* renamed from: e */
    private final AbstractC3573h f13839e;

    /* renamed from: f */
    private final C3426e f13840f;

    /* renamed from: g */
    private final C3466j f13841g;

    /* renamed from: h */
    private final AbstractC3536b f13842h;

    /* renamed from: i */
    private final C3854p f13843i;

    /* renamed from: j */
    private final AbstractC3840d f13844j;

    /* renamed from: l */
    private final AbstractC3419a f13846l;

    /* renamed from: k */
    private final List<ComponentCallbacks2C3474l> f13845k = new ArrayList();

    /* renamed from: m */
    private EnumC3429g f13847m = EnumC3429g.NORMAL;

    /* renamed from: com.bumptech.glide.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC3419a {
        /* renamed from: a */
        C3894f mo12728a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1, types: [com.bumptech.glide.load.q.d.h] */
    public ComponentCallbacks2C3418c(Context context, C3615k c3615k, AbstractC3573h abstractC3573h, AbstractC3541e abstractC3541e, AbstractC3536b abstractC3536b, C3854p c3854p, AbstractC3840d abstractC3840d, int i, AbstractC3419a abstractC3419a, Map<Class<?>, AbstractC3834m<?, ?>> map, List<AbstractC3893e<Object>> list, C3427f c3427f) {
        AbstractC3526l c3796z;
        C3759g c3759g;
        this.f13837c = c3615k;
        this.f13838d = abstractC3541e;
        this.f13842h = abstractC3536b;
        this.f13839e = abstractC3573h;
        this.f13843i = c3854p;
        this.f13844j = abstractC3840d;
        this.f13846l = abstractC3419a;
        Resources resources = context.getResources();
        C3466j c3466j = new C3466j();
        this.f13841g = c3466j;
        c3466j.mo12887s(new C3764l());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 27) {
            c3466j.mo12887s(new C3784q());
        }
        List<ImageHeaderParser> mo12875g = c3466j.mo12875g();
        C3809a c3809a = new C3809a(context, mo12875g, abstractC3541e, abstractC3536b);
        AbstractC3526l<ParcelFileDescriptor, Bitmap> m16677h = C3746c0.m16677h(abstractC3541e);
        C3778n c3778n = new C3778n(c3466j.mo12875g(), resources.getDisplayMetrics(), abstractC3541e, abstractC3536b);
        if (!c3427f.mo12745a(C3420d.C3423c.class) || i2 < 28) {
            C3759g c3759g2 = new C3759g(c3778n);
            c3796z = new C3796z(c3778n, abstractC3536b);
            c3759g = c3759g2;
        } else {
            c3796z = new C3790u();
            c3759g = new C3760h();
        }
        C3805e c3805e = new C3805e(context);
        C3701s.C3704c c3704c = new C3701s.C3704c(resources);
        C3701s.C3705d c3705d = new C3701s.C3705d(resources);
        C3701s.C3703b c3703b = new C3701s.C3703b(resources);
        C3701s.C3702a c3702a = new C3701s.C3702a(resources);
        C3745c c3745c = new C3745c(abstractC3536b);
        C3826a c3826a = new C3826a();
        C3829d c3829d = new C3829d();
        ContentResolver contentResolver = context.getContentResolver();
        c3466j.mo12870a(ByteBuffer.class, new C3658c()).mo12870a(InputStream.class, new C3706t(abstractC3536b)).mo12874e("Bitmap", ByteBuffer.class, Bitmap.class, c3759g).mo12874e("Bitmap", InputStream.class, Bitmap.class, c3796z);
        if (ParcelFileDescriptorRewinder.m15907c()) {
            c3466j.mo12874e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new C3792w(c3778n));
        }
        c3466j.mo12874e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, m16677h).mo12874e("Bitmap", AssetFileDescriptor.class, Bitmap.class, C3746c0.m16672c(abstractC3541e)).mo12873d(Bitmap.class, Bitmap.class, C3711v.C3712a.m16580a()).mo12874e("Bitmap", Bitmap.class, Bitmap.class, new C3743b0()).mo12871b(Bitmap.class, c3745c).mo12874e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C3739a(resources, c3759g)).mo12874e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C3739a(resources, c3796z)).mo12874e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C3739a(resources, m16677h)).mo12871b(BitmapDrawable.class, new C3742b(abstractC3541e, c3745c)).mo12874e("Gif", InputStream.class, C3813c.class, new C3825j(mo12875g, c3809a, abstractC3536b)).mo12874e("Gif", ByteBuffer.class, C3813c.class, c3809a).mo12871b(C3813c.class, new C3815d()).mo12873d(AbstractC3869a.class, AbstractC3869a.class, C3711v.C3712a.m16580a()).mo12874e("Bitmap", AbstractC3869a.class, Bitmap.class, new C3823h(abstractC3541e)).mo12872c(Uri.class, Drawable.class, c3805e).mo12872c(Uri.class, Bitmap.class, new C3795y(c3805e, abstractC3541e)).mo12888t(new C3798a.C3799a()).mo12873d(File.class, ByteBuffer.class, new C3659d.C3661b()).mo12873d(File.class, InputStream.class, new C3667f.C3673e()).mo12872c(File.class, File.class, new C3807a()).mo12873d(File.class, ParcelFileDescriptor.class, new C3667f.C3669b()).mo12873d(File.class, File.class, C3711v.C3712a.m16580a()).mo12888t(new C3498k.C3499a(abstractC3536b));
        if (ParcelFileDescriptorRewinder.m15907c()) {
            c3466j.mo12888t(new ParcelFileDescriptorRewinder.C3481a());
        }
        Class cls = Integer.TYPE;
        c3466j.mo12873d(cls, InputStream.class, c3704c).mo12873d(cls, ParcelFileDescriptor.class, c3703b).mo12873d(Integer.class, InputStream.class, c3704c).mo12873d(Integer.class, ParcelFileDescriptor.class, c3703b).mo12873d(Integer.class, Uri.class, c3705d).mo12873d(cls, AssetFileDescriptor.class, c3702a).mo12873d(Integer.class, AssetFileDescriptor.class, c3702a).mo12873d(cls, Uri.class, c3705d).mo12873d(String.class, InputStream.class, new C3662e.C3665c()).mo12873d(Uri.class, InputStream.class, new C3662e.C3665c()).mo12873d(String.class, InputStream.class, new C3707u.C3710c()).mo12873d(String.class, ParcelFileDescriptor.class, new C3707u.C3709b()).mo12873d(String.class, AssetFileDescriptor.class, new C3707u.C3708a()).mo12873d(Uri.class, InputStream.class, new C3647a.C3650c(context.getAssets())).mo12873d(Uri.class, ParcelFileDescriptor.class, new C3647a.C3649b(context.getAssets())).mo12873d(Uri.class, InputStream.class, new C3723b.C3724a(context)).mo12873d(Uri.class, InputStream.class, new C3725c.C3726a(context));
        if (i2 >= 29) {
            c3466j.mo12873d(Uri.class, InputStream.class, new C3727d.C3730c(context));
            c3466j.mo12873d(Uri.class, ParcelFileDescriptor.class, new C3727d.C3729b(context));
        }
        c3466j.mo12873d(Uri.class, InputStream.class, new C3714w.C3718d(contentResolver)).mo12873d(Uri.class, ParcelFileDescriptor.class, new C3714w.C3716b(contentResolver)).mo12873d(Uri.class, AssetFileDescriptor.class, new C3714w.C3715a(contentResolver)).mo12873d(Uri.class, InputStream.class, new C3719x.C3720a()).mo12873d(URL.class, InputStream.class, new C3732e.C3733a()).mo12873d(Uri.class, File.class, new C3682k.C3683a(context)).mo12873d(C3675g.class, InputStream.class, new C3721a.C3722a()).mo12873d(byte[].class, ByteBuffer.class, new C3651b.C3652a()).mo12873d(byte[].class, InputStream.class, new C3651b.C3656d()).mo12873d(Uri.class, Uri.class, C3711v.C3712a.m16580a()).mo12873d(Drawable.class, Drawable.class, C3711v.C3712a.m16580a()).mo12872c(Drawable.class, Drawable.class, new C3806f()).mo12889u(Bitmap.class, BitmapDrawable.class, new C3827b(resources)).mo12889u(Bitmap.class, byte[].class, c3826a).mo12889u(Drawable.class, byte[].class, new C3828c(abstractC3541e, c3826a, c3829d)).mo12889u(C3813c.class, byte[].class, c3829d);
        if (i2 >= 23) {
            AbstractC3526l<ByteBuffer, Bitmap> m16673d = C3746c0.m16673d(abstractC3541e);
            c3466j.mo12872c(ByteBuffer.class, Bitmap.class, m16673d);
            c3466j.mo12872c(ByteBuffer.class, BitmapDrawable.class, new C3739a(resources, m16673d));
        }
        this.f13840f = new C3426e(context, abstractC3536b, c3466j, new C3904f(), abstractC3419a, map, list, c3615k, c3427f, i);
    }

    /* renamed from: a */
    private static void m15640a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (!f13836b) {
            f13836b = true;
            m15644n(context, generatedAppGlideModule);
            f13836b = false;
            return;
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    /* renamed from: d */
    public static ComponentCallbacks2C3418c m15641d(Context context) {
        if (f13835a == null) {
            GeneratedAppGlideModule m15642e = m15642e(context.getApplicationContext());
            synchronized (ComponentCallbacks2C3418c.class) {
                if (f13835a == null) {
                    m15640a(context, m15642e);
                }
            }
        }
        return f13835a;
    }

    /* renamed from: e */
    private static GeneratedAppGlideModule m15642e(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e) {
            e = e;
            m15646r(e);
            return null;
        } catch (InstantiationException e2) {
            e = e2;
            m15646r(e);
            return null;
        } catch (NoSuchMethodException e3) {
            e = e3;
            m15646r(e);
            return null;
        } catch (InvocationTargetException e4) {
            e = e4;
            m15646r(e);
            return null;
        }
    }

    /* renamed from: m */
    private static C3854p m15643m(Context context) {
        C3938j.m17440e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m15641d(context).mo12720l();
    }

    /* renamed from: n */
    private static void m15644n(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        m15645o(context, new C3420d(), generatedAppGlideModule);
    }

    /* renamed from: o */
    private static void m15645o(Context context, C3420d c3420d, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<AbstractC3876b> emptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.mo12709c()) {
            emptyList = new C3878d(applicationContext).mo13578a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.mo12706d().isEmpty()) {
            Set<Class<?>> mo12706d = generatedAppGlideModule.mo12706d();
            Iterator<AbstractC3876b> it = emptyList.iterator();
            while (it.hasNext()) {
                AbstractC3876b next = it.next();
                if (mo12706d.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<AbstractC3876b> it2 = emptyList.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        c3420d.mo12735g(generatedAppGlideModule != null ? generatedAppGlideModule.mo12707e() : null);
        for (AbstractC3876b abstractC3876b : emptyList) {
            abstractC3876b.mo12758a(applicationContext, c3420d);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo12708b(applicationContext, c3420d);
        }
        ComponentCallbacks2C3418c mo12729a = c3420d.mo12729a(applicationContext);
        for (AbstractC3876b abstractC3876b2 : emptyList) {
            try {
                abstractC3876b2.mo12759b(applicationContext, mo12729a, mo12729a.f13841g);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + abstractC3876b2.getClass().getName(), e);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo6936a(applicationContext, mo12729a, mo12729a.f13841g);
        }
        applicationContext.registerComponentCallbacks(mo12729a);
        f13835a = mo12729a;
    }

    /* renamed from: r */
    private static void m15646r(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* renamed from: u */
    public static ComponentCallbacks2C3474l m15647u(Context context) {
        return m15643m(context).mo13530l(context);
    }

    /* renamed from: v */
    public static ComponentCallbacks2C3474l m15648v(View view) {
        return m15643m(view.getContext()).mo13531m(view);
    }

    /* renamed from: w */
    public static ComponentCallbacks2C3474l m15649w(FragmentActivity fragmentActivity) {
        return m15643m(fragmentActivity).mo13533o(fragmentActivity);
    }

    /* renamed from: b */
    public void mo12712b() {
        C3939k.m17441a();
        this.f13837c.mo13188e();
    }

    /* renamed from: c */
    public void mo12713c() {
        C3939k.m17442b();
        this.f13839e.mo13094b();
        this.f13838d.mo13045b();
        this.f13842h.mo13022b();
    }

    /* renamed from: f */
    public AbstractC3536b mo12714f() {
        return this.f13842h;
    }

    /* renamed from: g */
    public AbstractC3541e mo12715g() {
        return this.f13838d;
    }

    /* renamed from: h */
    public AbstractC3840d mo12716h() {
        return this.f13844j;
    }

    /* renamed from: i */
    public Context mo12717i() {
        return this.f13840f.getBaseContext();
    }

    /* renamed from: j */
    public C3426e mo12718j() {
        return this.f13840f;
    }

    /* renamed from: k */
    public C3466j mo12719k() {
        return this.f13841g;
    }

    /* renamed from: l */
    public C3854p mo12720l() {
        return this.f13843i;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        mo12713c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        mo12726s(i);
    }

    /* renamed from: p */
    public void mo12724p(ComponentCallbacks2C3474l componentCallbacks2C3474l) {
        synchronized (this.f13845k) {
            if (this.f13845k.contains(componentCallbacks2C3474l)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            this.f13845k.add(componentCallbacks2C3474l);
        }
    }

    /* renamed from: q */
    public boolean mo12725q(AbstractC3908i<?> abstractC3908i) {
        synchronized (this.f13845k) {
            for (ComponentCallbacks2C3474l componentCallbacks2C3474l : this.f13845k) {
                if (componentCallbacks2C3474l.mo12912E(abstractC3908i)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: s */
    public void mo12726s(int i) {
        C3939k.m17442b();
        synchronized (this.f13845k) {
            for (ComponentCallbacks2C3474l componentCallbacks2C3474l : this.f13845k) {
                componentCallbacks2C3474l.onTrimMemory(i);
            }
        }
        this.f13839e.mo13086a(i);
        this.f13838d.mo13044a(i);
        this.f13842h.mo13021a(i);
    }

    /* renamed from: t */
    public void mo12727t(ComponentCallbacks2C3474l componentCallbacks2C3474l) {
        synchronized (this.f13845k) {
            if (!this.f13845k.contains(componentCallbacks2C3474l)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            this.f13845k.remove(componentCallbacks2C3474l);
        }
    }
}
