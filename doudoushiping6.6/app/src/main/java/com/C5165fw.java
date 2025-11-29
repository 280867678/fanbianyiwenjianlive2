package com;

import android.app.Activity;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ۢۖۖۖۖۖۢۢۢۢۖۢۢۖۢۖۖۢۢۢۖۖۖۖۖۢۖۖۖۖ */
/* renamed from: com.fw */
/* loaded from: classes6.dex */
public class C5165fw {
    /* renamed from: a */
    public static void m52404a(final C7729jV jVVar, final Activity activity) {
        new Thread(new Runnable() { // from class: com.au
            @Override // java.lang.Runnable
            public final void run() {
                C5165fw.m52406a(activity, jVVar);
            }
        }).start();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:133:0x019f
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static void m52403a(dalvik.system.DexClassLoader r22, java.io.File r23, com.C7729jV r24, android.app.Activity r25) {
        /*
            Method dump skipped, instructions count: 1237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C5165fw.m52403a(dalvik.system.DexClassLoader, java.io.File, com.jV, android.app.Activity):void");
    }

    /* renamed from: a */
    public static /* synthetic */ void m52402a(AtomicReference atomicReference, AtomicReference atomicReference2, C7729jV jVVar, Activity activity) {
        try {
            m52403a((DexClassLoader) atomicReference.get(), (File) atomicReference2.get(), jVVar, activity);
        } catch (Exception e) {
            Toast.makeText(activity, String.format("Error:%s", Log.getStackTraceString(e)), 1).show();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m52406a(final Activity activity, final C7729jV jVVar) {
        DexClassLoader dexClassLoader;
        try {
            final AtomicReference atomicReference = new AtomicReference();
            final AtomicReference atomicReference2 = new AtomicReference(new File(activity.getFilesDir(), "loader.dat"));
            int intValue = jVVar.getCustomLoaderMode().intValue();
            if (intValue != 0) {
                boolean z = true;
                if (intValue == 1) {
                    atomicReference2.set(new File(jVVar.getCustomLoaderPath().replace("[sdcard]", Environment.getExternalStorageDirectory().getAbsolutePath())));
                    if (((File) atomicReference2.get()).exists()) {
                        dexClassLoader = new DexClassLoader(((File) atomicReference2.get()).getAbsolutePath(), activity.getCacheDir().getAbsolutePath(), null, activity.getClassLoader());
                    } else {
                        throw new Exception("file does not exist");
                    }
                } else if (intValue == 2) {
                    if (!((File) atomicReference2.get()).exists()) {
                        C5176gG gGVar = new C5176gG();
                        gGVar.m52385a(jVVar.getCustomLoaderPath());
                        C7952jb a = new C5196ga(new C4547eA(), gGVar.m52387a(), false).m52366a();
                        int i = a.f25985c;
                        if (i < 200 || i >= 300) {
                            z = false;
                        }
                        if (z) {
                            FileOutputStream fileOutputStream = new FileOutputStream((File) atomicReference2.get());
                            fileOutputStream.write(C11458rl.m33505a(a.f25989g.mo43712k().mo26128i()));
                            fileOutputStream.close();
                        }
                    }
                    dexClassLoader = new DexClassLoader(((File) atomicReference2.get()).getAbsolutePath(), activity.getCacheDir().getAbsolutePath(), null, activity.getClassLoader());
                } else {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bt
                        @Override // java.lang.Runnable
                        public final void run() {
                            C5165fw.m52402a(atomicReference, atomicReference2, jVVar, activity);
                        }
                    });
                }
            } else {
                FileOutputStream fileOutputStream2 = new FileOutputStream((File) atomicReference2.get());
                fileOutputStream2.write(C11458rl.m33505a(C5165fw.class.getResourceAsStream(jVVar.getCustomLoaderPath())));
                fileOutputStream2.close();
                dexClassLoader = new DexClassLoader(((File) atomicReference2.get()).getAbsolutePath(), activity.getCacheDir().getAbsolutePath(), null, activity.getClassLoader());
            }
            atomicReference.set(dexClassLoader);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bt
                @Override // java.lang.Runnable
                public final void run() {
                    C5165fw.m52402a(atomicReference, atomicReference2, jVVar, activity);
                }
            });
        } catch (Exception e) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.cz
                @Override // java.lang.Runnable
                public final void run() {
                    Toast.makeText(activity, String.format("Error:%s", Log.getStackTraceString(e)), 1).show();
                }
            });
        }
    }
}
