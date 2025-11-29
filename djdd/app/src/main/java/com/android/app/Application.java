package com.android.app;

import com.pgl.sys.ces.out.ISdkLite;
import java.lang.annotation.StringFogIgnore;
import java.lang.reflect.InvocationHandler;

/* compiled from: App.java */
/* loaded from: classes.dex */
public class Application extends android.app.Application implements InvocationHandler {

    /* renamed from: short  reason: not valid java name */
    private static final short[] f0short = null;

    /* renamed from: ۘ۫۟  reason: not valid java name and contains not printable characters */
    private static final short[] f1 = null;

    /* renamed from: ́  reason: not valid java name and contains not printable characters */
    private String f2 = "";

    /* renamed from: ۥ  reason: contains not printable characters */
    private Object f3;

    /* renamed from: ۦ  reason: contains not printable characters */
    private byte[][] f4;

    /* renamed from: ۬  reason: not valid java name and contains not printable characters */
    private android.app.Application f5;

    /* renamed from: ًٍٍٍٍٍََُُِِِْْٕٟٟٜٕٟٜٕٟٕٕٔٚٛٗٗٝ٘ٓٞٚٙٔٙٓ  reason: not valid java name and contains not printable characters */
    private static int m507(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-787532553);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍٍََِّْْْٟٟٟٖٟٟٕٕٖٗٝٛٓٝٓٓٓٙٛٓٗٚٙٙٝٛٚٛٓ  reason: not valid java name and contains not printable characters */
    private static String m508(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48235));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64094));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36236));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /*  JADX ERROR: Failed to set jump: 0x0a77 -> 0x06f8
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.addJump(ProcessInstructionsVisitor.java:144)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.initJumps(ProcessInstructionsVisitor.java:73)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.visit(ProcessInstructionsVisitor.java:40)
        */
    @Override // android.content.ContextWrapper
    protected void attachBaseContext(android.content.Context r86) {
        /*
            Method dump skipped, instructions count: 2864
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.Application.attachBaseContext(android.content.Context):void");
    }

    /* renamed from: ۖۥ໊ۙ͗  reason: not valid java name and contains not printable characters */
    public static String m509(String str) {
        char[] charArray = str.toCharArray();
        int i2 = 0;
        while (i2 < charArray.length) {
            charArray[i2] = (char) (charArray[i2] ^ 16032);
            if (i2 + 1 < charArray.length) {
                i2++;
                charArray[i2] = (char) (charArray[i2] ^ i2);
            }
            i2++;
        }
        return new String(charArray);
    }

    public Application() {
        while (true) {
            int i2 = 1709077 ^ 77343;
            while (true) {
                switch (i2) {
                    case -1834936334:
                        return;
                    case 1784330:
                        i2 = -1834936334;
                }
            }
        }
    }

    /*  JADX ERROR: Failed to set jump: 0x0cf8 -> 0x0a5a
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.addJump(ProcessInstructionsVisitor.java:144)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.initJumps(ProcessInstructionsVisitor.java:73)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.visit(ProcessInstructionsVisitor.java:40)
        */
    @Override // android.app.Application
    public void onCreate() {
        /*
            Method dump skipped, instructions count: 4165
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.Application.onCreate():void");
    }

    /*  JADX ERROR: Failed to set jump: 0x0a56 -> 0x07d6
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.addJump(ProcessInstructionsVisitor.java:144)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.initJumps(ProcessInstructionsVisitor.java:73)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.visit(ProcessInstructionsVisitor.java:40)
        */
    /* renamed from: ۬  reason: not valid java name and contains not printable characters */
    private final java.lang.Object m512(java.lang.Object r88, java.lang.String r89) {
        /*
            Method dump skipped, instructions count: 3232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.Application.m512(java.lang.Object, java.lang.String):java.lang.Object");
    }

    /*  JADX ERROR: Failed to set jump: 0x0d9c -> 0x09c4
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.addJump(ProcessInstructionsVisitor.java:144)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.initJumps(ProcessInstructionsVisitor.java:73)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.visit(ProcessInstructionsVisitor.java:40)
        */
    /* renamed from: ۬  reason: not valid java name and contains not printable characters */
    private void m514(android.app.Application r108) {
        /*
            Method dump skipped, instructions count: 3963
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.Application.m514(android.app.Application):void");
    }

    /*  JADX ERROR: Failed to set jump: 0x0953 -> 0x072a
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.addJump(ProcessInstructionsVisitor.java:144)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.initJumps(ProcessInstructionsVisitor.java:73)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.visit(ProcessInstructionsVisitor.java:40)
        */
    /* renamed from: ۬  reason: not valid java name and contains not printable characters */
    private void m515(android.content.Context r99) {
        /*
            Method dump skipped, instructions count: 2630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.Application.m515(android.content.Context):void");
    }

    /*  JADX ERROR: Failed to set jump: 0x10fc -> 0x0eba
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.addJump(ProcessInstructionsVisitor.java:144)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.initJumps(ProcessInstructionsVisitor.java:73)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.visit(ProcessInstructionsVisitor.java:40)
        */
    @Override // java.lang.reflect.InvocationHandler
    public java.lang.Object invoke(java.lang.Object r111, java.lang.reflect.Method r112, java.lang.Object[] r113) {
        /*
            Method dump skipped, instructions count: 5707
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.Application.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
    }

    /*  JADX ERROR: Failed to set jump: 0x097c -> 0x08d4
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.addJump(ProcessInstructionsVisitor.java:144)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.initJumps(ProcessInstructionsVisitor.java:73)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.visit(ProcessInstructionsVisitor.java:40)
        */
    /* renamed from: ۦ  reason: contains not printable characters */
    private void m510(java.lang.Object r102) {
        /*
            Method dump skipped, instructions count: 3599
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.Application.m510(java.lang.Object):void");
    }

    /*  JADX ERROR: Failed to set jump: 0x0c7a -> 0x08cc
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.addJump(ProcessInstructionsVisitor.java:144)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.initJumps(ProcessInstructionsVisitor.java:73)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.visit(ProcessInstructionsVisitor.java:40)
        */
    /* renamed from: ́  reason: not valid java name and contains not printable characters */
    private final void m505(android.content.Context r105) {
        /*
            Method dump skipped, instructions count: 3202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.Application.m505(android.content.Context):void");
    }

    /*  JADX ERROR: Failed to set jump: 0x083a -> 0x0792
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.addJump(ProcessInstructionsVisitor.java:144)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.initJumps(ProcessInstructionsVisitor.java:73)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.visit(ProcessInstructionsVisitor.java:40)
        */
    @android.annotation.TargetApi(19)
    /* renamed from: ۬  reason: not valid java name and contains not printable characters */
    private android.app.Application m511() {
        /*
            Method dump skipped, instructions count: 2808
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.Application.m511():android.app.Application");
    }

    /*  JADX ERROR: Failed to set jump: 0x0acd -> 0x0758
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.addJump(ProcessInstructionsVisitor.java:144)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.initJumps(ProcessInstructionsVisitor.java:73)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.visit(ProcessInstructionsVisitor.java:40)
        */
    /* renamed from: ۬  reason: not valid java name and contains not printable characters */
    private final void m516(java.lang.Object r87, java.lang.String r88, java.lang.Object r89) {
        /*
            Method dump skipped, instructions count: 3009
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.Application.m516(java.lang.Object, java.lang.String, java.lang.Object):void");
    }

    /*  JADX ERROR: Failed to set jump: 0x10b0 -> 0x0ae8
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.addJump(ProcessInstructionsVisitor.java:144)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.initJumps(ProcessInstructionsVisitor.java:73)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.visit(ProcessInstructionsVisitor.java:40)
        */
    /* renamed from: ́  reason: not valid java name and contains not printable characters */
    private final java.lang.Object m504() {
        /*
            Method dump skipped, instructions count: 4387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.Application.m504():java.lang.Object");
    }

    /*  JADX ERROR: Failed to set jump: 0x12e5 -> 0x0e86
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.addJump(ProcessInstructionsVisitor.java:144)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.initJumps(ProcessInstructionsVisitor.java:73)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.visit(ProcessInstructionsVisitor.java:40)
        */
    /* renamed from: ۬  reason: not valid java name and contains not printable characters */
    public static java.lang.String m513(java.lang.Object r119) {
        /*
            Method dump skipped, instructions count: 5405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.Application.m513(java.lang.Object):java.lang.String");
    }

    /*  JADX ERROR: Failed to set jump: 0x0a2b -> 0x08a8
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.addJump(ProcessInstructionsVisitor.java:144)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.initJumps(ProcessInstructionsVisitor.java:73)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.visit(ProcessInstructionsVisitor.java:40)
        */
    /* renamed from: ́  reason: not valid java name and contains not printable characters */
    private void m506(java.lang.Object r102) {
        /*
            Method dump skipped, instructions count: 3479
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.Application.m506(java.lang.Object):void");
    }

    /* compiled from: #RR */
    @StringFogIgnore
    /* loaded from: classes.dex */
    final class DATA {

        /* renamed from: a  reason: collision with root package name */
        public static String f1222a = m517("筝⎧Ǵ\uf8e8筝⏀ǭ\uf8b2筷⎽Ǽ\uf8f2筩⎟Ǽ\uf8e7笌⎡Ǵ\uf8e5筝⎽Ǹ\uf8e6筝⎽ǋ\uf8d5笍⎮Ǹ\uf8e8筩⎗ǥ\uf8e2筓⎩Ƥ\uf8e2筣⎟Ǜ\uf8f6筐⎧Ǹ\uf8e7筒⎧ǈ\uf8e8筩⎝Ǽ\uf8b1筓⏐Ǵ\uf8df筒⎽Ǉ\uf8d3筒⎗ǌ\uf8d5筝⏀Ǟ\uf8f7筩⎧ǭ\uf8b2筸⏄ǹ\uf8d8筥⎚Ǐ\uf8d8筭⎟ǹ\uf8e8筲⏂ƣ\uf8df筶⏁ƨ\uf8b8笇⏎ǹ\uf8af筝⎤ǻ\uf8c2筮⎬ǻ\uf8e8筳⎣ǻ\uf8b4筧⎣ơ\uf8fe筣⎌ƫ\uf8e5筑⎦ǀ\uf8e8筌⎝Ǵ\uf8f8筡⎛Ǻ\uf8c2笇⎝Ǩ\uf8cf筓⏉Ǩ\uf8dd笉⏃ǀ\uf8d8筄⏍ǹ\uf8d8筥⎚Ǐ\uf8d8筭⎢Ǒ\uf8bb筐⎗Ǜ\uf8bd笋⎡Ƴ\uf8be笁⎷ǌ\uf8b1筐⏐Ǵ\uf8db筒⎽Ǉ\uf8d3筒⎗ǀ\uf8dc筒⏋ǎ\uf8d8笂⎥Ǌ\uf8f4笌⏀Ǵ\uf8c4策⏍ǥ\uf8b1筮⎚Ǵ\uf8f7筩⏀Ǆ\uf8b1筩⏀ǀ\uf8f6筩⏀ǻ\uf8c8策⏍ǥ\uf8f9筮⎚Ǵ\uf8f7筩⎪ǌ\uf8b1筩⏀ǀ\uf8f6筩⏀ǻ\uf8c8筸⏄ǀ\uf8e2筕⏎Ǻ\uf8af筝⎠ǻ\uf8c2筮⎬ǻ\uf8e8筥⎪Ǵ\uf8bf筷⎈ǀ\uf8d8筄⏍ǹ\uf8d8筥⎚Ǐ\uf8d8筭⎟ǹ\uf8e8筲⏂ƣ\uf8df筶⏁ƨ\uf8b8笇⏎ǹ\uf8af筝⎤ǻ\uf8c2筮⎬ǻ\uf8e8筳⎣ǻ\uf8b4筧⎣ơ\uf8fe筣⎌ƫ\uf8e5筑⎦ǀ\uf8e8筌⎝Ǵ\uf8f8筡⎛Ǒ\uf8bb筓⎽Ʈ\uf8e2筁⎰Ǻ\uf8b6筁⎢Ơ\uf8bc筩⎧ǭ\uf8b2筐⎧ǌ\uf8e5筦⎧Ǆ\uf8dd筐⎗Ǜ\uf8bd笋⎡Ƴ\uf8be笁⎷ǌ\uf8b1筐⏐Ǵ\uf8db筒⎽Ǉ\uf8d3筒⎗ǀ\uf8dc筒⏋ǎ\uf8d8笂⎥Ǌ\uf8f4笌⏀Ǻ\uf8e7笎⏐Ǵ\uf8db筒⎽Ƣ\uf8b8筴⏁ǜ\uf8e2筅⏍ǥ\uf8e7筸⏄Ǵ\uf8d8筑⎜Ǵ\uf8e8筯⎘ƣ\uf8d8筝⏍Ǟ\uf8d0笋⎙Ǟ\uf8d0筑⎗ƥ\uf8cf筗⎸ƭ\uf8f3策⎌ǩ\uf8f5筝⎢ǃ\uf8b1筓⎽Ǫ\uf8bf笉⎮ƨ\uf8d9筳⏋ǆ\uf8c3笃⎼Ǻ\uf8f6筷⎽ǀ\uf8b5筝⎅ǥ\uf8b8筆⎼Ǹ\uf8f5筳⎸ǿ\uf8c8筕⏅ǉ\uf8b4筷⏐ǃ\uf8af筵⎰Ǒ\uf8bb笍⎪Ǟ\uf8f6笌⎰ǔ\uf8c7笆⎦ǫ\uf8cf笁⎦ǻ\uf8b6筤⎋Ǩ\uf8c3笉⎈ǫ\uf8e0笆⏋Ǯ\uf8d6筏⎅Ǽ\uf8e3笉⎸ǌ\uf8f6筺⎇Ǜ\uf8df筠⎗ơ\uf8e7笅⏆ǜ\uf8c4筑⏁ǋ\uf8d8筯⎏ǃ\uf8b3筯⏁ǘ\uf8bf筳⎞ǈ\uf8f5筐⎗Ǩ\uf8bb筺⎭Ʃ\uf8f6筯⏈Ǔ\uf8c4筸⏄Ǫ\uf8e2筄⎯ǯ\uf8c5筕⎅ƥ\uf8d9筮⏏ƫ\uf8b7筃⎨Ʀ\uf8c4笚⎊ƥ\uf8dd笏⎍ǭ\uf8c5筡⎿Ǹ\uf8da笌⎨Ƣ\uf8d1笋⎭Ʃ\uf8f8筑⎙Ǵ\uf8b2筑⎗Ǵ\uf8d5筝⎤ǻ\uf8c2笋⏇ǝ\uf8be筵⎝Ǭ\uf8b2筌⎘Ǵ\uf8d8筡⎜Ǵ\uf8e8筯⎘Ǟ\uf8d8筓⎤Ư\uf8b2笁⎏Ǒ\uf8bb筗⏎Ǚ\uf8af笇⎣Ǟ\uf8e5笀⎋ǥ\uf8d1筶⏎ǝ\uf8de筐⏁Ǐ\uf8d6筵⎾ǎ\uf8f7筏⎅ǁ\uf8b5筠⎟Ư\uf8e6笊⎣ǅ\uf8c8筋⎌ƭ\uf8e2笃⎆Ƭ\uf8f8筳⎋Ǚ\uf8f1筥⎝ǁ\uf8bc笈⏁ƨ\uf8e1笃⏌Ǫ\uf8d9策⎨Ƴ\uf8d4筤⎅ǚ\uf8db筢⎥Ǫ\uf8bc筳⏋Ǣ\uf8fe筸⏄ǋ\uf8f5筠⎰Ǐ\uf8e5筷⎞ǋ\uf8d1笂⎪ǎ\uf8df筃⏆ǚ\uf8f7筪⎏Ǫ\uf8c2筇⎌Ƴ\uf8e2筳⏄ƫ\uf8e1答⎩Ǭ\uf8af笇⎎Ǐ\uf8b8筬⎫ǽ\uf8c5筬⎡Ǌ\uf8c8筯⎻ǫ\uf8c3筌⏃Ʃ\uf8fa筯⎤Ǌ\uf8b5筅⎯ƨ\uf8b2筩⎜Ǉ\uf8e1筄⎞Ǥ\uf8e2筢⎬Ǧ\uf8f1笚⎪Ǒ\uf8bb笂⏋Ǫ\uf8d8筱⎇ǭ\uf8b5笎⏈Ǐ\uf8d2筗⏍ǰ\uf8ec筸⏄").intern();

        /* renamed from: b  reason: collision with root package name */
        public static String f1223b = m517("筳⏅Ơ\uf8fb笃⏊ƨ\uf8c7筎⎩Ʃ\uf8b4筲⎗ƥ\uf8b9").intern();

        /* renamed from: c  reason: collision with root package name */
        public static String f1224c = m517("笃⎿Ơ\uf8b9笈⎻").intern();

        /* renamed from: d  reason: collision with root package name */
        public static String f1225d = m517("筳⏅Ơ\uf8fb笃⎾Ʀ\uf8b4笊⎿Ǚ\uf8b4笏⎺ƨ\uf8ba筎⎺ƣ").intern();

        /* renamed from: ٌٌٌٍٍَُُِِْْٟٖٕٖٖٟٛٙٗٝٝٗٝٚٗٔٓٛٞٞٝٝٝٝٚ٘ٛٗ  reason: not valid java name and contains not printable characters */
        private static String m517(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 31818));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 9344));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1763));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌٌٍَُُِّّّْٜٕٖٜٟٟٜٜٖٖٞٗٚٓٛ٘ٝٗٝٗٚٗٙٛ  reason: not valid java name and contains not printable characters */
        private static int m518(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 996252005;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        private DATA() {
        }
    }
}
