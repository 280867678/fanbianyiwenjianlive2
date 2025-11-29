package cd;

import android.app.Activity;
import com.cloudinject.feature.App;
import com.cloudinject.feature.ann.Dex2C;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import rxc.Observable;
import rxc.Subscriber;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̗̗̙̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22498 {
    private static AtomicInteger mCount = new AtomicInteger(0);

    /* renamed from: ̖̖̙̖̙̙̖  reason: not valid java name and contains not printable characters */
    public static boolean f68302;

    /* renamed from: ̙̙̙̙̖̖̗  reason: not valid java name and contains not printable characters */
    private static C22498 f68303;
    private Activity mActivity;

    /* renamed from: ̖̖̙̖̙̖̗  reason: not valid java name and contains not printable characters */
    private File f68304;

    /* renamed from: ̖̖̙̙̗̙̖  reason: not valid java name and contains not printable characters */
    private DexClassLoader f68305;

    /* renamed from: ̖̙̖̙̗̙̖  reason: not valid java name and contains not printable characters */
    private Object f68306;

    /* renamed from: ̗̖ */
    public static C22498 m69372(Activity activity) {
        if (f68303 == null) {
            f68303 = new C22498();
        }
        C22498 r0 = f68303;
        r0.mActivity = activity;
        return r0;
    }

    public void init() {
        DexClassLoader dexClassLoader;
        this.f68304 = new File(this.mActivity.getCacheDir(), CryptoBox.decrypt("F16533F57FBF200AA27C6BAD4C0CD1A3336767E6D41F8274"));
        if (!(this.f68306 == null || (dexClassLoader = this.f68305) == null)) {
            try {
                Method declaredMethod = dexClassLoader.loadClass(CryptoBox.decrypt("E55BADC7A42829C63751916332AE6719A29BB7348E647C35DDAB250A1E68CB9A")).getDeclaredMethod(CryptoBox.decrypt("0DA32AC07856B764"), Activity.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(this.f68306, this.mActivity);
            } catch (Throwable unused) {
            }
        }
        if (!f68302 && !C22371.m72676(App.getContext()) && !C22371.m72675()) {
            f68302 = true;
            new C22381(new Observable.OnSubscribe() { // from class: cd.-$$Lambda$̖̗̗̙̖̙$ElGVCrAT3Y6qdXgwwX0N6pP_95s
                @Override // rxc.functions.Action1
                public final void call(Object obj) {
                    C22498.this.m69373((Subscriber) obj);
                }
            }).m69591(new C22497(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗ */
    public /* synthetic */ void m69373(Subscriber subscriber) {
        String str = C22402.m69553(C22400.f68051, 0, m72893());
        if (C22415.m69520(str)) {
            m72894();
        } else {
            subscriber.onNext(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗̗̙̙̖̗  reason: not valid java name and contains not printable characters */
    public synchronized void m72894() {
        if (mCount.addAndGet(1) <= 3) {
            if (!C22450.f68102.containsKey(CryptoBox.decrypt("CEFDF5660E4D8517"))) {
                C22450.f68102.put(CryptoBox.decrypt("CEFDF5660E4D8517"), "");
                C22450 r0 = new C22450();
                r0.setHost(CryptoBox.decrypt("CEFDF5660E4D8517"));
                r0.m72764(CryptoBox.decrypt("715E042F67B345B5420EB9460FA156EA535AC348BC33823C"));
                r0.m69415(new String[]{CryptoBox.decrypt("805DC61EDA235195E08E2B9BAEA3D64FE4CAEDE81E02921AF5E92E609F9E764771DE2A73DE3A4D814F8FC1561DF692783BF8785C05CD18A03B4843384D2724C1630EEC6339993691BF605B9BE61B0C39"), CryptoBox.decrypt("805DC61EDA2351955C55BAC4E212008B8A1C8B596F88FE7C4C8B9CAD8D107AEB5AB23443ADBA5E7787CA5129624E7F0E3F5E0BFDBB9DBC52"), CryptoBox.decrypt("805DC61EDA235195794DD2D5DC48C0A4A149B844610E15DFEC46E64350E0F19AD14373C53717954C56C7CF69A54AEDB6BA846F085ABC3A4481A75D7254FA57508019F9BD6DB6C3F2")});
                r0.m72765();
            }
        }
    }

    /* renamed from: ̗̗̙̖̖̙  reason: not valid java name and contains not printable characters */
    private Map<String, String> m72893() {
        Hashtable hashtable = new Hashtable();
        hashtable.put(CryptoBox.decrypt("3996248F1B7DB6D6"), App.APP_ID);
        hashtable.put(CryptoBox.decrypt("500273F9288CEB77"), C22366.m72660(App.getContext()));
        hashtable.put(CryptoBox.decrypt("27FFD0B1C8335859"), C22489.m72878());
        hashtable.put(CryptoBox.decrypt("C8307CEC83253B1A"), App.getContext().getPackageName());
        hashtable.put(CryptoBox.decrypt("445B62F8EDB77385"), String.valueOf(C22367.m72662(App.getContext())));
        hashtable.put(CryptoBox.decrypt("6B82958083B352BB"), String.valueOf(C22367.m72661(App.getContext())));
        return hashtable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗ */
    public void m69374(String str, String str2) {
        C22439.m69428(str2, this.f68304.getAbsolutePath(), 0, new C22496(this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̖̙̗  reason: not valid java name and contains not printable characters */
    public void m72892(String str) {
        String sb;
        StringBuilder sb2 = new StringBuilder();
        File file = C22372.m69602(App.getContext().getFilesDir(), CryptoBox.decrypt("998DFAA85811831E"));
        C22372.m69595(file);
        String str2 = m72891(str);
        if (str2 == null) {
            C22489.m72881(CryptoBox.decrypt("16ABC304991985C4"));
            C22372.m72679(str);
            return;
        }
        try {
            try {
                try {
                    try {
                        if (this.f68305 == null) {
                            this.f68305 = new DexClassLoader(str2, file.getAbsolutePath(), null, ClassLoader.getSystemClassLoader());
                        }
                        Class loadClass = this.f68305.loadClass(CryptoBox.decrypt("E55BADC7A42829C63751916332AE6719A29BB7348E647C35DDAB250A1E68CB9A"));
                        if (this.f68306 == null) {
                            this.f68306 = loadClass.getConstructor(new Class[0]).newInstance(new Object[0]);
                        }
                        Method declaredMethod = loadClass.getDeclaredMethod(CryptoBox.decrypt("A141A5ACC1B2944C"), Activity.class, String.class, String.class);
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(this.f68306, this.mActivity, App.APP_ID, C22366.m72660(this.mActivity));
                        f68302 = true;
                        C22372.m72679(str2);
                        C22372.m69598(file);
                        C22372.m69598(C22372.m69596(new File(str2).getParent(), CryptoBox.decrypt("35624B7835798D89")));
                        sb = sb2.toString();
                        if (!C22415.m72736(sb)) {
                            return;
                        }
                    } catch (InvocationTargetException e) {
                        sb2.append(C22406.m69549(App.getContext(), e));
                        C22372.m72679(str2);
                        C22372.m69598(file);
                        C22372.m69598(C22372.m69596(new File(str2).getParent(), CryptoBox.decrypt("35624B7835798D89")));
                        sb = sb2.toString();
                        if (!C22415.m72736(sb)) {
                            return;
                        }
                    }
                } catch (ClassNotFoundException e2) {
                    sb2.append(C22406.m69549(App.getContext(), e2));
                    C22372.m72679(str2);
                    C22372.m69598(file);
                    C22372.m69598(C22372.m69596(new File(str2).getParent(), CryptoBox.decrypt("35624B7835798D89")));
                    sb = sb2.toString();
                    if (!C22415.m72736(sb)) {
                        return;
                    }
                } catch (IllegalAccessException e3) {
                    sb2.append(C22406.m69549(App.getContext(), e3));
                    C22372.m72679(str2);
                    C22372.m69598(file);
                    C22372.m69598(C22372.m69596(new File(str2).getParent(), CryptoBox.decrypt("35624B7835798D89")));
                    sb = sb2.toString();
                    if (!C22415.m72736(sb)) {
                        return;
                    }
                }
            } catch (InstantiationException e4) {
                sb2.append(C22406.m69549(App.getContext(), e4));
                C22372.m72679(str2);
                C22372.m69598(file);
                C22372.m69598(C22372.m69596(new File(str2).getParent(), CryptoBox.decrypt("35624B7835798D89")));
                sb = sb2.toString();
                if (!C22415.m72736(sb)) {
                    return;
                }
            } catch (NoSuchMethodException e5) {
                sb2.append(C22406.m69549(App.getContext(), e5));
                C22372.m72679(str2);
                C22372.m69598(file);
                C22372.m69598(C22372.m69596(new File(str2).getParent(), CryptoBox.decrypt("35624B7835798D89")));
                sb = sb2.toString();
                if (!C22415.m72736(sb)) {
                    return;
                }
            }
            f68302 = false;
            C22372.m72679(str);
            C22489.m72881(CryptoBox.decrypt("16ABC304991985C4"));
            C22402.m69556(CryptoBox.decrypt("B6F7519866F39E535F2F64AA203F71E76AC2AC915822EC56941A47865788227D"), sb);
        } catch (Throwable th) {
            C22372.m72679(str2);
            C22372.m69598(file);
            C22372.m69598(C22372.m69596(new File(str2).getParent(), CryptoBox.decrypt("35624B7835798D89")));
            String sb3 = sb2.toString();
            if (C22415.m72736(sb3)) {
                f68302 = false;
                C22372.m72679(str);
                C22489.m72881(CryptoBox.decrypt("16ABC304991985C4"));
                C22402.m69556(CryptoBox.decrypt("B6F7519866F39E535F2F64AA203F71E76AC2AC915822EC56941A47865788227D"), sb3);
            }
            throw th;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:35:0x00a5
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: ̖̖̖  reason: not valid java name and contains not printable characters */
    private java.lang.String m72891(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.C22498.m72891(java.lang.String):java.lang.String");
    }
}
