package com.alibaba.android.arouter.core;

import android.content.Context;
import android.util.LruCache;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.service.AutowiredService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import java.util.ArrayList;
import java.util.List;

@Route(path = "/arouter/service/autowired")
public class AutowiredServiceImpl implements AutowiredService {
    private List<String> blackList;
    private LruCache<String, ISyringe> classCache;

    public void init(Context context) {
        this.classCache = new LruCache(66);
        this.blackList = new ArrayList();
    }

    public void autowire(java.lang.Object r5) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r0 = r5.getClass();
        r0 = r0.getName();
        r1 = r4.blackList;	 Catch:{ Exception -> 0x004f }
        r1 = r1.contains(r0);	 Catch:{ Exception -> 0x004f }
        if (r1 != 0) goto L_0x0054;	 Catch:{ Exception -> 0x004f }
    L_0x0010:
        r1 = r4.classCache;	 Catch:{ Exception -> 0x004f }
        r1 = r1.get(r0);	 Catch:{ Exception -> 0x004f }
        r1 = (com.alibaba.android.arouter.facade.template.ISyringe) r1;	 Catch:{ Exception -> 0x004f }
        if (r1 != 0) goto L_0x0046;	 Catch:{ Exception -> 0x004f }
    L_0x001a:
        r1 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x004f }
        r1.<init>();	 Catch:{ Exception -> 0x004f }
        r2 = r5.getClass();	 Catch:{ Exception -> 0x004f }
        r2 = r2.getName();	 Catch:{ Exception -> 0x004f }
        r1.append(r2);	 Catch:{ Exception -> 0x004f }
        r2 = "$$ARouter$$Autowired";	 Catch:{ Exception -> 0x004f }
        r1.append(r2);	 Catch:{ Exception -> 0x004f }
        r1 = r1.toString();	 Catch:{ Exception -> 0x004f }
        r1 = java.lang.Class.forName(r1);	 Catch:{ Exception -> 0x004f }
        r2 = 0;	 Catch:{ Exception -> 0x004f }
        r3 = new java.lang.Class[r2];	 Catch:{ Exception -> 0x004f }
        r1 = r1.getConstructor(r3);	 Catch:{ Exception -> 0x004f }
        r2 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x004f }
        r1 = r1.newInstance(r2);	 Catch:{ Exception -> 0x004f }
        r1 = (com.alibaba.android.arouter.facade.template.ISyringe) r1;	 Catch:{ Exception -> 0x004f }
    L_0x0046:
        r1.inject(r5);	 Catch:{ Exception -> 0x004f }
        r5 = r4.classCache;	 Catch:{ Exception -> 0x004f }
        r5.put(r0, r1);	 Catch:{ Exception -> 0x004f }
        goto L_0x0054;
    L_0x004f:
        r5 = r4.blackList;
        r5.add(r0);
    L_0x0054:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.arouter.core.AutowiredServiceImpl.autowire(java.lang.Object):void");
    }
}
