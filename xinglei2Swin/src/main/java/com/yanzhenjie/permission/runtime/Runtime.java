package com.yanzhenjie.permission.runtime;

import android.os.Build.VERSION;
import com.yanzhenjie.permission.Setting;
import com.yanzhenjie.permission.runtime.setting.RuntimeSetting;
import com.yanzhenjie.permission.source.Source;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Runtime {
    private static final PermissionRequestFactory FACTORY;
    private static List<String> sManifestPermissions;
    private Source mSource;

    public interface PermissionRequestFactory {
        PermissionRequest create(Source source);
    }

    static {
        if (VERSION.SDK_INT >= 23) {
            FACTORY = new MRequestFactory();
        } else {
            FACTORY = new LRequestFactory();
        }
    }

    public Runtime(Source source) {
        this.mSource = source;
    }

    public PermissionRequest permission(String... strArr) {
        checkPermissions(strArr);
        return FACTORY.create(this.mSource).permission(strArr);
    }

    public PermissionRequest permission(String[]... strArr) {
        List arrayList = new ArrayList();
        for (Object[] asList : strArr) {
            arrayList.addAll(Arrays.asList(asList));
        }
        return permission((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public Setting setting() {
        return new RuntimeSetting(this.mSource);
    }

    private void checkPermissions(String... strArr) {
        if (sManifestPermissions == null) {
            sManifestPermissions = getManifestPermissions(this.mSource.getContext());
        }
        if (strArr == null || strArr.length == 0) {
            throw new IllegalArgumentException("Please enter at least one permission.");
        }
        int length = strArr.length;
        int i = 0;
        while (i < length) {
            if (sManifestPermissions.contains(strArr[i])) {
                i++;
            } else {
                throw new IllegalStateException(String.format("The permission %1$s is not registered in manifest.xml", new Object[]{strArr[i]}));
            }
        }
    }

    private static java.util.List<java.lang.String> getManifestPermissions(android.content.Context r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r2.getPackageManager();	 Catch:{ NameNotFoundException -> 0x0026 }
        r2 = r2.getPackageName();	 Catch:{ NameNotFoundException -> 0x0026 }
        r1 = 4096; // 0x1000 float:5.74E-42 double:2.0237E-320;	 Catch:{ NameNotFoundException -> 0x0026 }
        r2 = r0.getPackageInfo(r2, r1);	 Catch:{ NameNotFoundException -> 0x0026 }
        r2 = r2.requestedPermissions;	 Catch:{ NameNotFoundException -> 0x0026 }
        if (r2 == 0) goto L_0x001e;	 Catch:{ NameNotFoundException -> 0x0026 }
    L_0x0012:
        r0 = r2.length;	 Catch:{ NameNotFoundException -> 0x0026 }
        if (r0 == 0) goto L_0x001e;	 Catch:{ NameNotFoundException -> 0x0026 }
    L_0x0015:
        r2 = java.util.Arrays.asList(r2);	 Catch:{ NameNotFoundException -> 0x0026 }
        r2 = java.util.Collections.unmodifiableList(r2);	 Catch:{ NameNotFoundException -> 0x0026 }
        return r2;	 Catch:{ NameNotFoundException -> 0x0026 }
    L_0x001e:
        r2 = new java.lang.IllegalStateException;	 Catch:{ NameNotFoundException -> 0x0026 }
        r0 = "You did not register any permissions in the manifest.xml.";	 Catch:{ NameNotFoundException -> 0x0026 }
        r2.<init>(r0);	 Catch:{ NameNotFoundException -> 0x0026 }
        throw r2;	 Catch:{ NameNotFoundException -> 0x0026 }
    L_0x0026:
        r2 = new java.lang.AssertionError;
        r0 = "Package name cannot be found.";
        r2.<init>(r0);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yanzhenjie.permission.runtime.Runtime.getManifestPermissions(android.content.Context):java.util.List<java.lang.String>");
    }
}
