package com.coloros.ocs.base.common.api;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.coloros.ocs.base.IServiceBroker;
import com.coloros.ocs.base.common.CapabilityInfo;
import com.coloros.ocs.base.common.HandlerC1210a;
import com.coloros.ocs.base.p055a.C1203b;

/* access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.common.api.a */
public class HandlerC1214a extends HandlerC1210a {

    /* renamed from: a */
    private final String f1293a = HandlerC1214a.class.getSimpleName();

    /* renamed from: b */
    private BaseClient f1294b;

    /* renamed from: a */
    static HandlerC1214a m1624a(BaseClient baseClient) {
        HandlerThread handlerThread = new HandlerThread("base_client");
        handlerThread.start();
        return new HandlerC1214a(handlerThread.getLooper(), baseClient);
    }

    private HandlerC1214a(Looper looper, BaseClient baseClient) {
        super(looper);
        this.f1294b = baseClient;
    }

    public void handleMessage(Message message) {
        int i = message.what;
        C1203b.m1594b(this.f1293a, "base client handler what ".concat(String.valueOf(i)));
        if (i == 1) {
            BaseClient baseClient = this.f1294b;
            C1203b.m1595c(BaseClient.f1264a, "onAuthenticateSucceed");
            baseClient.f1265b = 1;
            baseClient.f1267d = (CapabilityInfo) message.obj;
            C1203b.m1594b(BaseClient.f1264a, "handleAuthenticateSuccess");
            if (baseClient.f1270g == null) {
                baseClient.mo21841a((Handler) null);
            }
            Message obtain = Message.obtain();
            obtain.what = 100;
            baseClient.f1270g.sendMessage(obtain);
            baseClient.mo21839a();
        } else if (i == 2) {
            BaseClient baseClient2 = this.f1294b;
            int i2 = message.arg1;
            C1203b.m1594b(BaseClient.f1264a, "onFailed time");
            if (baseClient2.f1268e != null) {
                baseClient2.f1266c.getApplicationContext().unbindService(baseClient2.f1268e);
                baseClient2.f1271h = null;
            }
            baseClient2.f1265b = 4;
            baseClient2.f1267d = BaseClient.m1609b(i2);
            C1203b.m1594b(BaseClient.f1264a, "connect failed , error code is ".concat(String.valueOf(i2)));
            if (i2 == 1002 || i2 == 1003 || i2 == 1004 || i2 == 1005 || i2 == 1006 || i2 == 1007 || i2 == 1008) {
                baseClient2.mo21840a(i2);
                AbstractC1220e eVar = baseClient2.f1269f;
                if (eVar != null) {
                    eVar.mo21873a();
                }
            }
        } else if (i == 3) {
            BaseClient baseClient3 = this.f1294b;
            IServiceBroker iServiceBroker = baseClient3.f1271h;
            if (iServiceBroker != null && iServiceBroker.asBinder() != null && baseClient3.f1271h.asBinder().isBinderAlive()) {
                try {
                    C1203b.m1594b(BaseClient.f1264a, "thread handle authenticate");
                    baseClient3.f1271h.handleAuthentication(baseClient3.getClientName(), "1.0.1", 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x005d: INVOKE  
                          (wrap: com.coloros.ocs.base.IServiceBroker : 0x004f: IGET  (r0v10 com.coloros.ocs.base.IServiceBroker) = (r6v9 'baseClient3' com.coloros.ocs.base.common.api.BaseClient) com.coloros.ocs.base.common.api.BaseClient.h com.coloros.ocs.base.IServiceBroker)
                          (wrap: java.lang.String : 0x0051: INVOKE  (r1v15 java.lang.String) = (r6v9 'baseClient3' com.coloros.ocs.base.common.api.BaseClient) type: VIRTUAL call: com.coloros.ocs.base.common.api.BaseClient.getClientName():java.lang.String)
                          ("1.0.1")
                          (wrap: com.coloros.ocs.base.common.api.BaseClient$1 : 0x005a: CONSTRUCTOR  (r3v4 com.coloros.ocs.base.common.api.BaseClient$1) = (r6v9 'baseClient3' com.coloros.ocs.base.common.api.BaseClient) call: com.coloros.ocs.base.common.api.BaseClient.1.<init>(com.coloros.ocs.base.common.api.BaseClient):void type: CONSTRUCTOR)
                         type: INTERFACE call: com.coloros.ocs.base.IServiceBroker.handleAuthentication(java.lang.String, java.lang.String, com.coloros.ocs.base.IAuthenticationListener):void in method: com.coloros.ocs.base.common.api.a.handleMessage(android.os.Message):void, file: classes2.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:255)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:217)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:110)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:56)
                        	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:93)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:59)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:99)
                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:306)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:69)
                        	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:93)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:59)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:99)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:143)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:63)
                        	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:93)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:59)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:99)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:143)
                        	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:176)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:153)
                        	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:176)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:153)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:63)
                        	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:93)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:59)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:244)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:237)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:342)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:295)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:264)
                        	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.util.ArrayList.forEach(ArrayList.java:1257)
                        	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:390)
                        	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                        Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x005a: CONSTRUCTOR  (r3v4 com.coloros.ocs.base.common.api.BaseClient$1) = (r6v9 'baseClient3' com.coloros.ocs.base.common.api.BaseClient) call: com.coloros.ocs.base.common.api.BaseClient.1.<init>(com.coloros.ocs.base.common.api.BaseClient):void type: CONSTRUCTOR in method: com.coloros.ocs.base.common.api.a.handleMessage(android.os.Message):void, file: classes2.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:255)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:119)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:103)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:806)
                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:746)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:367)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:249)
                        	... 33 more
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.coloros.ocs.base.common.api.BaseClient, state: GENERATED_AND_UNLOADED
                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:215)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:630)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:363)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:230)
                        	... 39 more
                        */
                    /*
                    // Method dump skipped, instructions count: 268
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.coloros.ocs.base.common.api.HandlerC1214a.handleMessage(android.os.Message):void");
                }
            }
