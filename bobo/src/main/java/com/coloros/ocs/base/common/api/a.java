package com.coloros.ocs.base.common.api;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.coloros.ocs.base.a.b;
import com.coloros.ocs.base.common.CapabilityInfo;

/* access modifiers changed from: package-private */
public class a extends com.coloros.ocs.base.common.a {
    private final String a = a.class.getSimpleName();
    private BaseClient b;

    static a a(BaseClient baseClient) {
        HandlerThread handlerThread = new HandlerThread("base_client");
        handlerThread.start();
        return new a(handlerThread.getLooper(), baseClient);
    }

    private a(Looper looper, BaseClient baseClient) {
        super(looper);
        this.b = baseClient;
    }

    public void handleMessage(Message message) {
        int i = message.what;
        b.b(this.a, "base client handler what ".concat(String.valueOf(i)));
        if (i == 1) {
            BaseClient baseClient = this.b;
            b.c(BaseClient.a, "onAuthenticateSucceed");
            baseClient.b = 1;
            baseClient.d = (CapabilityInfo) message.obj;
            b.b(BaseClient.a, "handleAuthenticateSuccess");
            if (baseClient.g == null) {
                baseClient.a((Handler) null);
            }
            Message obtain = Message.obtain();
            obtain.what = 100;
            baseClient.g.sendMessage(obtain);
            baseClient.a();
        } else if (i == 2) {
            BaseClient baseClient2 = this.b;
            int i2 = message.arg1;
            b.b(BaseClient.a, "onFailed time");
            if (baseClient2.e != null) {
                baseClient2.c.getApplicationContext().unbindService(baseClient2.e);
                baseClient2.h = null;
            }
            baseClient2.b = 4;
            baseClient2.d = BaseClient.b(i2);
            b.b(BaseClient.a, "connect failed , error code is ".concat(String.valueOf(i2)));
            if (i2 == 1002 || i2 == 1003 || i2 == 1004 || i2 == 1005 || i2 == 1006 || i2 == 1007 || i2 == 1008) {
                baseClient2.a(i2);
                if (baseClient2.f != null) {
                    baseClient2.f.a();
                }
            }
        } else if (i == 3) {
            BaseClient baseClient3 = this.b;
            if (baseClient3.h != null && baseClient3.h.asBinder() != null && baseClient3.h.asBinder().isBinderAlive()) {
                try {
                    b.b(BaseClient.a, "thread handle authenticate");
                    baseClient3.h.handleAuthentication(baseClient3.getClientName(), "1.0.1", 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x005c: INVOKE  
                          (wrap: com.coloros.ocs.base.IServiceBroker : 0x004f: IGET  (r0v11 com.coloros.ocs.base.IServiceBroker) = (r6v10 'baseClient3' com.coloros.ocs.base.common.api.BaseClient) com.coloros.ocs.base.common.api.BaseClient.h com.coloros.ocs.base.IServiceBroker)
                          (wrap: java.lang.String : 0x0051: INVOKE  (r1v15 java.lang.String) = (r6v10 'baseClient3' com.coloros.ocs.base.common.api.BaseClient) type: VIRTUAL call: com.coloros.ocs.base.common.api.BaseClient.getClientName():java.lang.String)
                          ("1.0.1")
                          (wrap: com.coloros.ocs.base.common.api.BaseClient$1 : 0x0059: CONSTRUCTOR  (r3v4 com.coloros.ocs.base.common.api.BaseClient$1) = (r6v10 'baseClient3' com.coloros.ocs.base.common.api.BaseClient) call: com.coloros.ocs.base.common.api.BaseClient.1.<init>(com.coloros.ocs.base.common.api.BaseClient):void type: CONSTRUCTOR)
                         type: INTERFACE call: com.coloros.ocs.base.IServiceBroker.handleAuthentication(java.lang.String, java.lang.String, com.coloros.ocs.base.IAuthenticationListener):void in method: com.coloros.ocs.base.common.api.a.handleMessage(android.os.Message):void, file: classes.dex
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
                        Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0059: CONSTRUCTOR  (r3v4 com.coloros.ocs.base.common.api.BaseClient$1) = (r6v10 'baseClient3' com.coloros.ocs.base.common.api.BaseClient) call: com.coloros.ocs.base.common.api.BaseClient.1.<init>(com.coloros.ocs.base.common.api.BaseClient):void type: CONSTRUCTOR in method: com.coloros.ocs.base.common.api.a.handleMessage(android.os.Message):void, file: classes.dex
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
                    // Method dump skipped, instructions count: 264
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.coloros.ocs.base.common.api.a.handleMessage(android.os.Message):void");
                }
            }
