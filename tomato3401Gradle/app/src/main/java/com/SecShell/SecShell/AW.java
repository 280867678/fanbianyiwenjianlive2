package com.SecShell.SecShell;

import android.app.Application;
import android.content.Context;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public class AW extends Application {

    /* renamed from: a  reason: collision with root package name */
    public static Application f263a;

    static {
        System.loadLibrary("SecShell");
        H.i();
    }

    /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x20E9), method: com.SecShell.SecShell.AW.attachBaseContext(android.content.Context):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x000D: UNKNOWN(0x10E9), method: com.SecShell.SecShell.AW.attachBaseContext(android.content.Context):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000D: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0013: UNKNOWN(0x20E9), method: com.SecShell.SecShell.AW.attachBaseContext(android.content.Context):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0013: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0017: UNKNOWN(0x10E9), method: com.SecShell.SecShell.AW.attachBaseContext(android.content.Context):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0017: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.content.ContextWrapper
    protected void attachBaseContext(android.content.Context r3) {
        /*
            r2 = this;
            super.attachBaseContext(r3)
            java.lang.String r0 = ""
            java.lang.String r1 = com.SecShell.SecShell.H.APPNAME
            // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x20E9)'
            r0 = r0
            return r0
            r0 = move-result
            if (r0 != 0) goto L23
            // decode failed: Unknown instruction: '0x000D: UNKNOWN(0x10E9)'
            if (r0 < r0) goto L10
            r0 = move-result
            java.lang.String r1 = com.SecShell.SecShell.H.APPNAME
            // decode failed: Unknown instruction: '0x0013: UNKNOWN(0x20E9)'
            monitor-enter(r0)
            return r0
            r0 = move-result
            // decode failed: Unknown instruction: '0x0017: UNKNOWN(0x10E9)'
            r0[r0] = r0
            r0 = move-result
            android.app.Application r0 = (android.app.Application) r0
            com.SecShell.SecShell.AW.f263a = r0
            goto L23
            r0 = 0
            com.SecShell.SecShell.AW.f263a = r0
            android.app.Application r0 = com.SecShell.SecShell.AW.f263a
            com.SecShell.SecShell.H.attach(r0, r3)
        */
        throw new UnsupportedOperationException("Method not decompiled: com.SecShell.SecShell.AW.attachBaseContext(android.content.Context):void");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        Application application = f263a;
        return application != null ? application : super.getApplicationContext();
    }

    /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x20E9), method: com.SecShell.SecShell.AW.onConfigurationChanged(android.content.res.Configuration):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(android.content.res.Configuration r2) {
        /*
            r1 = this;
            super.onConfigurationChanged(r2)
            android.app.Application r0 = com.SecShell.SecShell.AW.f263a
            if (r0 == 0) goto La
            // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x20E9)'
            double r0 = r32 / r0
            r4.<init>()
        */
        throw new UnsupportedOperationException("Method not decompiled: com.SecShell.SecShell.AW.onConfigurationChanged(android.content.res.Configuration):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x000D: UNKNOWN(0x10E9), method: com.SecShell.SecShell.AW.onCreate():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000D: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0010: UNKNOWN(0x10E9), method: com.SecShell.SecShell.AW.onCreate():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0010: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x001C: UNKNOWN(0x20E9), method: com.SecShell.SecShell.AW.onCreate():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x001C: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0021: UNKNOWN(0x20E9), method: com.SecShell.SecShell.AW.onCreate():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0021: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0026: UNKNOWN(0x30E9), method: com.SecShell.SecShell.AW.onCreate():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0026: UNKNOWN(0x30E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.app.Application
    public void onCreate() {
        /*
            r3 = this;
            super.onCreate()
            android.app.Application r0 = com.SecShell.SecShell.AW.f263a
            if (r0 == 0) goto L29
            r1 = 0
            com.SecShell.SecShell.H.attach(r0, r1)
            android.app.Application r0 = com.SecShell.SecShell.AW.f263a
            // decode failed: Unknown instruction: '0x000D: UNKNOWN(0x10E9)'
            double r0 = r0 % r0
            // decode failed: Unknown instruction: '0x0010: UNKNOWN(0x10E9)'
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r0 = move-result
            com.google.zxing.BinaryBitmap.getHeight()
            r0 = move-result
            java.lang.Class<android.view.LayoutInflater> r1 = android.view.LayoutInflater.class
            java.lang.String r2 = "mContext"
            // decode failed: Unknown instruction: '0x001C: UNKNOWN(0x20E9)'
            monitor-exit(r0)
            int r0 = r0.length
            r1 = move-result
            r2 = 1
            // decode failed: Unknown instruction: '0x0021: UNKNOWN(0x20E9)'
            return r0
            int r0 = r0.length
            android.app.Application r2 = com.SecShell.SecShell.AW.f263a
            // decode failed: Unknown instruction: '0x0026: UNKNOWN(0x30E9)'
            r0 = {ul} // fill-array
        */
        throw new UnsupportedOperationException("Method not decompiled: com.SecShell.SecShell.AW.onCreate():void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x10E9), method: com.SecShell.SecShell.AW.onLowMemory():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        /*
            r1 = this;
            super.onLowMemory()
            android.app.Application r0 = com.SecShell.SecShell.AW.f263a
            if (r0 == 0) goto La
            // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x10E9)'
            int r0 = r0 + r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.SecShell.SecShell.AW.onLowMemory():void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x10E9), method: com.SecShell.SecShell.AW.onTerminate():void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.app.Application
    public void onTerminate() {
        /*
            r1 = this;
            super.onTerminate()
            android.app.Application r0 = com.SecShell.SecShell.AW.f263a
            if (r0 == 0) goto La
            // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x10E9)'
            int r0 = r0 - r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.SecShell.SecShell.AW.onTerminate():void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0009: UNKNOWN(0x20E9), method: com.SecShell.SecShell.AW.onTrimMemory(int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0009: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.app.Application, android.content.ComponentCallbacks2
    @android.annotation.TargetApi(14)
    public void onTrimMemory(int r2) {
        /*
            r1 = this;
            super.onTrimMemory(r2)
            android.app.Application r0 = com.SecShell.SecShell.AW.f263a
            if (r0 == 0) goto Lc
            android.app.Application r0 = com.SecShell.SecShell.AW.f263a
            // decode failed: Unknown instruction: '0x0009: UNKNOWN(0x20E9)'
            int r0 = r0 * r0
            boolean r0 = r0 instanceof android.support.constraint.motion.KeyCycleOscillator.WavePoint
        */
        throw new UnsupportedOperationException("Method not decompiled: com.SecShell.SecShell.AW.onTrimMemory(int):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x20E9), method: com.SecShell.SecShell.AW.registerActivityLifecycleCallbacks(android.app.Application$ActivityLifecycleCallbacks):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.app.Application
    @android.annotation.TargetApi(14)
    public void registerActivityLifecycleCallbacks(android.app.Application.ActivityLifecycleCallbacks r2) {
        /*
            r1 = this;
            super.registerActivityLifecycleCallbacks(r2)
            android.app.Application r0 = com.SecShell.SecShell.AW.f263a
            if (r0 == 0) goto La
            // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x20E9)'
            int r0 = r0 / r0
            boolean r0 = r0 instanceof android.support.constraint.motion.KeyCycleOscillator.WavePoint
        */
        throw new UnsupportedOperationException("Method not decompiled: com.SecShell.SecShell.AW.registerActivityLifecycleCallbacks(android.app.Application$ActivityLifecycleCallbacks):void");
    }
}
