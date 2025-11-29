package com;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import arm.ee;
import arm.ga;
import arm.jf;
import arm.m6;
import arm.m9;
import arm.o9;
import arm.u6;
import arm.u8;
import arm.v6;
import arm.wd;
import arm.ye;
import com.bumptech.glide.load.ImageHeaderParser;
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
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ۢۖۢۢۖۖۖۖۖۖۖۢۖۖۖۖۖۖۢۖۢۢۖۢۖۢۖۖۢۢ */
/* renamed from: com.jp */
/* loaded from: classes6.dex */
public class ComponentCallbacks2C7966jp implements ComponentCallbacks2 {

    /* renamed from: i */
    public static volatile ComponentCallbacks2C7966jp f26024i;

    /* renamed from: j */
    public static volatile boolean f26025j;

    /* renamed from: a */
    public final AbstractC3942cI f26026a;

    /* renamed from: b */
    public final AbstractC4595em f26027b;

    /* renamed from: c */
    public final C7986kI f26028c;

    /* renamed from: d */
    public final C8528nO f26029d;

    /* renamed from: e */
    public final AbstractC7969js f26030e;

    /* renamed from: f */
    public final C4369dI f26031f;

    /* renamed from: g */
    public final AbstractC11463rq f26032g;

    /* renamed from: h */
    public final List<u6> f26033h = new ArrayList();

    public ComponentCallbacks2C7966jp(Context context, u8 u8Var, ga gaVar, o9 o9Var, m9 m9Var, ee eeVar, wd wdVar, int i, m6.a aVar, Map<Class<?>, v6<?, ?>> map, List<ye<Object>> list, boolean z, boolean z2) {
        AbstractC2029Q q;
        AbstractC2029Q q2;
        ComponentCallbacks2C7966jp jpVar;
        EnumC8081ly lyVar = EnumC8081ly.NORMAL;
        this.f26026a = o9Var;
        this.f26030e = m9Var;
        this.f26027b = gaVar;
        this.f26031f = eeVar;
        this.f26032g = wdVar;
        Resources resources = context.getResources();
        C8528nO nOVar = new C8528nO();
        this.f26029d = nOVar;
        nOVar.f27526g.m42211a(new C2028P());
        if (Build.VERSION.SDK_INT >= 27) {
            C8528nO nOVar2 = this.f26029d;
            nOVar2.f27526g.m42211a(new C4600er());
        }
        List<ImageHeaderParser> a = this.f26029d.m42198a();
        C3473bN bNVar = new C3473bN(context, a, o9Var, m9Var);
        C8553nn nnVar = new C8553nn(o9Var, new C8552nm());
        C3470bK bKVar = new C3470bK(this.f26029d.m42198a(), resources.getDisplayMetrics(), o9Var, m9Var);
        if (!z2 || Build.VERSION.SDK_INT < 28) {
            q = new C11462rp(bKVar);
            q2 = new C7999kV(bKVar, m9Var);
        } else {
            q2 = new C7581hg();
            q = new C11438rR();
        }
        C11492sS sSVar = new C11492sS(context);
        C3465bF bFVar = new C3465bF(resources);
        C3466bG bGVar = new C3466bG(resources);
        C3464bE bEVar = new C3464bE(resources);
        C3463bD bDVar = new C3463bD(resources);
        C8534nU nUVar = new C8534nU(m9Var);
        C7711jD jDVar = new C7711jD();
        C8042lL lLVar = new C8042lL();
        ContentResolver contentResolver = context.getContentResolver();
        C8528nO nOVar3 = this.f26029d;
        nOVar3.f27521b.m43550a(ByteBuffer.class, new C7971ju());
        nOVar3.f27521b.m43550a(InputStream.class, new C3941cH(m9Var));
        nOVar3.f27522c.m42104a("Bitmap", q, ByteBuffer.class, Bitmap.class);
        nOVar3.f27522c.m42104a("Bitmap", q2, InputStream.class, Bitmap.class);
        if (C3797bx.m57870c()) {
            C8528nO nOVar4 = this.f26029d;
            nOVar4.f27522c.m42104a("Bitmap", new C7649iO(bKVar), ParcelFileDescriptor.class, Bitmap.class);
        }
        C8528nO nOVar5 = this.f26029d;
        nOVar5.f27522c.m42104a("Bitmap", nnVar, ParcelFileDescriptor.class, Bitmap.class);
        nOVar5.f27522c.m42104a("Bitmap", new C8553nn(o9Var, new C8549nj(null)), AssetFileDescriptor.class, Bitmap.class);
        nOVar5.f27520a.m31499a(Bitmap.class, Bitmap.class, C4597eo.f13333a);
        nOVar5.f27522c.m42104a("Bitmap", new C8507mu(), Bitmap.class, Bitmap.class);
        nOVar5.f27523d.m34223a(Bitmap.class, nUVar);
        nOVar5.f27522c.m42104a("BitmapDrawable", new C8505ms(resources, q), ByteBuffer.class, BitmapDrawable.class);
        nOVar5.f27522c.m42104a("BitmapDrawable", new C8505ms(resources, q2), InputStream.class, BitmapDrawable.class);
        nOVar5.f27522c.m42104a("BitmapDrawable", new C8505ms(resources, nnVar), ParcelFileDescriptor.class, BitmapDrawable.class);
        nOVar5.f27523d.m34223a(BitmapDrawable.class, new C8545nf(o9Var, nUVar));
        nOVar5.f27522c.m42104a("Gif", new C7650iP(a, bNVar, m9Var), InputStream.class, C4366dF.class);
        nOVar5.f27522c.m42104a("Gif", bNVar, ByteBuffer.class, C4366dF.class);
        nOVar5.f27523d.m34223a(C4366dF.class, new C4602et());
        nOVar5.f27520a.m31499a(AbstractC3934cA.class, AbstractC3934cA.class, C4597eo.f13333a);
        nOVar5.f27522c.m42104a("Bitmap", new C7597hh(o9Var), AbstractC3934cA.class, Bitmap.class);
        nOVar5.f27522c.m42104a("legacy_append", sSVar, Uri.class, Drawable.class);
        nOVar5.f27522c.m42104a("legacy_append", new C8019kp(sSVar, o9Var), Uri.class, Bitmap.class);
        nOVar5.f27524e.m33659a(new C8576oJ());
        nOVar5.f27520a.m31499a(File.class, ByteBuffer.class, new C8015kl());
        nOVar5.f27520a.m31499a(File.class, InputStream.class, new C8037lG());
        nOVar5.f27522c.m42104a("legacy_append", new C2030R(), File.class, File.class);
        nOVar5.f27520a.m31499a(File.class, ParcelFileDescriptor.class, new C8034lD());
        nOVar5.f27520a.m31499a(File.class, File.class, C4597eo.f13333a);
        nOVar5.f27524e.m33659a(new C16588w(m9Var));
        if (C3797bx.m57870c()) {
            jpVar = this;
            C8528nO nOVar6 = jpVar.f26029d;
            nOVar6.f27524e.m33659a(new C3795bv());
        } else {
            jpVar = this;
        }
        C8528nO nOVar7 = jpVar.f26029d;
        nOVar7.f27520a.m31499a(Integer.TYPE, InputStream.class, bFVar);
        nOVar7.f27520a.m31499a(Integer.TYPE, ParcelFileDescriptor.class, bEVar);
        nOVar7.f27520a.m31499a(Integer.class, InputStream.class, bFVar);
        nOVar7.f27520a.m31499a(Integer.class, ParcelFileDescriptor.class, bEVar);
        nOVar7.f27520a.m31499a(Integer.class, Uri.class, bGVar);
        nOVar7.f27520a.m31499a(Integer.TYPE, AssetFileDescriptor.class, bDVar);
        nOVar7.f27520a.m31499a(Integer.class, AssetFileDescriptor.class, bDVar);
        nOVar7.f27520a.m31499a(Integer.TYPE, Uri.class, bGVar);
        nOVar7.f27520a.m31499a(String.class, InputStream.class, new C7993kP());
        nOVar7.f27520a.m31499a(Uri.class, InputStream.class, new C7993kP());
        nOVar7.f27520a.m31499a(String.class, InputStream.class, new C4543dx());
        nOVar7.f27520a.m31499a(String.class, ParcelFileDescriptor.class, new C4542dw());
        nOVar7.f27520a.m31499a(String.class, AssetFileDescriptor.class, new C4541dv());
        nOVar7.f27520a.m31499a(Uri.class, InputStream.class, new C7579he());
        nOVar7.f27520a.m31499a(Uri.class, InputStream.class, new C7574hZ(context.getAssets()));
        nOVar7.f27520a.m31499a(Uri.class, ParcelFileDescriptor.class, new C7573hY(context.getAssets()));
        nOVar7.f27520a.m31499a(Uri.class, InputStream.class, new C7662ib(context));
        nOVar7.f27520a.m31499a(Uri.class, InputStream.class, new C7647iM(context));
        if (Build.VERSION.SDK_INT >= 29) {
            C8528nO nOVar8 = jpVar.f26029d;
            nOVar8.f27520a.m31499a(Uri.class, InputStream.class, new C7974jx(context));
            C8528nO nOVar9 = jpVar.f26029d;
            nOVar9.f27520a.m31499a(Uri.class, ParcelFileDescriptor.class, new C7973jw(context));
        }
        C8528nO nOVar10 = jpVar.f26029d;
        nOVar10.f27520a.m31499a(Uri.class, InputStream.class, new C5128fb(contentResolver));
        nOVar10.f27520a.m31499a(Uri.class, ParcelFileDescriptor.class, new C4685fa(contentResolver));
        nOVar10.f27520a.m31499a(Uri.class, AssetFileDescriptor.class, new C4572eZ(contentResolver));
        nOVar10.f27520a.m31499a(Uri.class, InputStream.class, new C4662fD());
        nOVar10.f27520a.m31499a(URL.class, InputStream.class, new C8017kn());
        nOVar10.f27520a.m31499a(Uri.class, File.class, new C11206pC(context));
        nOVar10.f27520a.m31499a(C8504mr.class, InputStream.class, new C7493gv());
        nOVar10.f27520a.m31499a(byte[].class, ByteBuffer.class, new C7642iH());
        nOVar10.f27520a.m31499a(byte[].class, InputStream.class, new C7645iK());
        nOVar10.f27520a.m31499a(Uri.class, Uri.class, C4597eo.f13333a);
        nOVar10.f27520a.m31499a(Drawable.class, Drawable.class, C4597eo.f13333a);
        nOVar10.f27522c.m42104a("legacy_append", new C12061tD(), Drawable.class, Drawable.class);
        nOVar10.f27525f.m42148a(Bitmap.class, BitmapDrawable.class, new C8020kq(resources));
        nOVar10.f27525f.m42148a(Bitmap.class, byte[].class, jDVar);
        nOVar10.f27525f.m42148a(Drawable.class, byte[].class, new C8000kW(o9Var, jDVar, lLVar));
        nOVar10.f27525f.m42148a(C4366dF.class, byte[].class, lLVar);
        if (Build.VERSION.SDK_INT >= 23) {
            C8553nn nnVar2 = new C8553nn(o9Var, new C8550nk());
            jpVar.f26029d.f27522c.m42104a("legacy_append", nnVar2, ByteBuffer.class, Bitmap.class);
            C8528nO nOVar11 = jpVar.f26029d;
            nOVar11.f27522c.m42104a("legacy_append", new C8505ms(resources, nnVar2), ByteBuffer.class, BitmapDrawable.class);
        }
        jpVar.f26028c = new C7986kI(context, m9Var, jpVar.f26029d, new C4670fL(), aVar, map, list, u8Var, z, i);
    }

    /* renamed from: a */
    public static void m43691a(Context context, AbstractC12072tO tOVar) {
        if (!f26025j) {
            f26025j = true;
            C8010kg kgVar = new C8010kg();
            Context applicationContext = context.getApplicationContext();
            List<AbstractC7651iQ> list = Collections.emptyList();
            if (tOVar == null || tOVar.m44354a()) {
                Log.isLoggable("ManifestParser", 3);
                ArrayList arrayList = new ArrayList();
                try {
                    ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
                    if (applicationInfo.metaData == null) {
                        Log.isLoggable("ManifestParser", 3);
                    } else {
                        if (Log.isLoggable("ManifestParser", 2)) {
                            String str = "Got app info metadata: " + applicationInfo.metaData;
                        }
                        for (String str2 : applicationInfo.metaData.keySet()) {
                            if ("GlideModule".equals(applicationInfo.metaData.get(str2))) {
                                arrayList.add(C8021kr.m43605a(str2));
                                Log.isLoggable("ManifestParser", 3);
                            }
                        }
                        Log.isLoggable("ManifestParser", 3);
                    }
                    list = arrayList;
                } catch (PackageManager.NameNotFoundException e) {
                    throw new RuntimeException("Unable to find metadata to parse GlideModules", e);
                }
            }
            if (tOVar != null && !tOVar.m31477b().isEmpty()) {
                Set<Class<?>> b = tOVar.m31477b();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    AbstractC7651iQ iQVar = (AbstractC7651iQ) it2.next();
                    if (b.contains(iQVar.getClass())) {
                        if (Log.isLoggable("Glide", 3)) {
                            String str3 = "AppGlideModule excludes manifest GlideModule: " + iQVar;
                        }
                        it2.remove();
                    }
                }
            }
            if (Log.isLoggable("Glide", 3)) {
                for (AbstractC7651iQ iQVar2 : list) {
                    StringBuilder a = C7565hQ.m44562a("Discovered GlideModule from manifest: ");
                    a.append(iQVar2.getClass());
                    a.toString();
                }
            }
            kgVar.f26147m = tOVar != null ? tOVar.m31476c() : null;
            for (AbstractC7651iQ iQVar3 : list) {
                iQVar3.mo44353a(applicationContext, kgVar);
            }
            if (tOVar != null) {
                tOVar.mo44353a(applicationContext, kgVar);
            }
            if (kgVar.f26140f == null) {
                kgVar.f26140f = ExecutorServiceC7578hd.m44542c();
            }
            if (kgVar.f26141g == null) {
                kgVar.f26141g = ExecutorServiceC7578hd.m44543b();
            }
            if (kgVar.f26148n == null) {
                int i = ExecutorServiceC7578hd.m44544a() >= 4 ? 2 : 1;
                AbstractC7576hb hbVar = AbstractC7576hb.f25322b;
                if (!TextUtils.isEmpty("animation")) {
                    kgVar.f26148n = new ExecutorServiceC7578hd(new ThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC7575ha("animation", hbVar, true)));
                } else {
                    throw new IllegalArgumentException(C7565hQ.m44560a("Name must be non-null and non-empty, but given: ", "animation"));
                }
            }
            if (kgVar.f26143i == null) {
                kgVar.f26143i = new C4661fC(new C5168fz(applicationContext));
            }
            if (kgVar.f26144j == null) {
                kgVar.f26144j = new C11493sT();
            }
            if (kgVar.f26137c == null) {
                int i2 = kgVar.f26143i.f13554a;
                if (i2 > 0) {
                    kgVar.f26137c = new C11204pA(i2);
                } else {
                    kgVar.f26137c = new C3943cJ();
                }
            }
            if (kgVar.f26138d == null) {
                kgVar.f26138d = new C8569oC(kgVar.f26143i.f13557d);
            }
            if (kgVar.f26139e == null) {
                kgVar.f26139e = new C4596en(kgVar.f26143i.f13555b);
            }
            if (kgVar.f26142h == null) {
                kgVar.f26142h = new C4540du(applicationContext);
            }
            if (kgVar.f26136b == null) {
                kgVar.f26136b = new C11364px(kgVar.f26139e, kgVar.f26142h, kgVar.f26141g, kgVar.f26140f, new ExecutorServiceC7578hd(new ThreadPoolExecutor(0, Integer.MAX_VALUE, ExecutorServiceC7578hd.f25323b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new ThreadFactoryC7575ha("source-unlimited", AbstractC7576hb.f25322b, false))), kgVar.f26148n, false);
            }
            List<ye<Object>> list2 = kgVar.f26149o;
            kgVar.f26149o = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
            ComponentCallbacks2C7966jp jpVar = new ComponentCallbacks2C7966jp(applicationContext, kgVar.f26136b, kgVar.f26139e, kgVar.f26137c, kgVar.f26138d, new C4369dI(kgVar.f26147m), kgVar.f26144j, kgVar.f26145k, kgVar.f26146l, kgVar.f26135a, kgVar.f26149o, false, false);
            for (AbstractC7651iQ iQVar4 : list) {
                try {
                    iQVar4.mo44355a(applicationContext, jpVar, jpVar.f26029d);
                } catch (AbstractMethodError e2) {
                    StringBuilder a2 = C7565hQ.m44562a("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ");
                    a2.append(iQVar4.getClass().getName());
                    throw new IllegalStateException(a2.toString(), e2);
                }
            }
            if (tOVar != null) {
                tOVar.mo44355a(applicationContext, jpVar, jpVar.f26029d);
            }
            applicationContext.registerComponentCallbacks(jpVar);
            f26024i = jpVar;
            f26025j = false;
            return;
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    /* renamed from: a */
    public static void m43688a(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* renamed from: a */
    public void m43689a(ComponentCallbacks2C11272po poVar) {
        synchronized (this.f26033h) {
            if (!this.f26033h.contains(poVar)) {
                this.f26033h.add(poVar);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
    }

    /* renamed from: a */
    public boolean m43690a(jf<?> jfVar) {
        synchronized (this.f26033h) {
            Iterator<u6> it2 = this.f26033h.iterator();
            while (it2.hasNext()) {
                if (it2.next().m34054b(jfVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: b */
    public void m43687b(ComponentCallbacks2C11272po poVar) {
        synchronized (this.f26033h) {
            if (this.f26033h.contains(poVar)) {
                this.f26033h.remove(poVar);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        C12065tH.m31492a();
        ((C4594el) this.f26027b).m55367a(0L);
        this.f26026a.mo34253a();
        this.f26030e.mo42133a();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        C12065tH.m31492a();
        Iterator<u6> it2 = this.f26033h.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                throw null;
            }
        }
        C4596en enVar = (C4596en) this.f26027b;
        if (enVar != null) {
            if (i >= 40) {
                enVar.m55367a(0L);
            } else if (i >= 20 || i == 15) {
                enVar.m55367a(enVar.m55368a() / 2);
            }
            this.f26026a.mo34252a(i);
            this.f26030e.mo42132a(i);
            return;
        }
        throw null;
    }

    /* renamed from: a */
    public static ComponentCallbacks2C7966jp m43692a(Context context) {
        if (f26024i == null) {
            AbstractC12072tO tOVar = null;
            try {
                tOVar = (AbstractC12072tO) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                Log.isLoggable("Glide", 5);
            } catch (IllegalAccessException e) {
                m43688a(e);
                throw null;
            } catch (InstantiationException e2) {
                m43688a(e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                m43688a(e3);
                throw null;
            } catch (InvocationTargetException e4) {
                m43688a(e4);
                throw null;
            }
            synchronized (ComponentCallbacks2C7966jp.class) {
                if (f26024i == null) {
                    m43691a(context, tOVar);
                }
            }
        }
        return f26024i;
    }

    /* renamed from: a */
    public static ComponentCallbacks2C11272po m43693a(Activity activity) {
        C11458rl.m33503a(activity, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m43692a((Context) activity).f26031f.m56001a(activity);
    }
}
