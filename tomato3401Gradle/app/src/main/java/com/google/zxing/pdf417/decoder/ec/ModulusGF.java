package com.google.zxing.pdf417.decoder.ec;

/*  JADX ERROR: NullPointerException in pass: ExtractFieldInit
    java.lang.NullPointerException
    */
/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public final class ModulusGF {
    public static final ModulusGF PDF417_GF = new ModulusGF(929, 3);
    private final int[] expTable;
    private final int[] logTable;
    private final int modulus;
    private final ModulusPoly one;
    private final ModulusPoly zero;

    /*  JADX ERROR: Failed to decode insn: 0x0003: UNKNOWN(0x56E6), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.<init>(int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0003: UNKNOWN(0x56E6)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x000B: UNKNOWN(0x50E8), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.<init>(int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000B: UNKNOWN(0x50E8)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0013: UNKNOWN(0x54E5), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.<init>(int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0013: UNKNOWN(0x54E5)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0022: UNKNOWN(0x52E5), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.<init>(int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0022: UNKNOWN(0x52E5)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0024: UNKNOWN(0x53E5), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.<init>(int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0024: UNKNOWN(0x53E5)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0036: UNKNOWN(0x56E8), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.<init>(int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0036: UNKNOWN(0x56E8)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0041: UNKNOWN(0x56E8), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.<init>(int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0041: UNKNOWN(0x56E8)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    private ModulusGF(int r6, int r7) {
        /*
            r5 = this;
            r5.<init>()
            // decode failed: Unknown instruction: '0x0003: UNKNOWN(0x56E6)'
            r0 = 2340757218615331(0x850e802856023, double:1.1564877269727434E-308)
            int[] r0 = new int[r6]
            // decode failed: Unknown instruction: '0x000B: UNKNOWN(0x50E8)'
            r0 = move-result
            r0 = 0
            r1 = 1
            r2 = 0
            r3 = 1
            if (r2 >= r6) goto L1d
            // decode failed: Unknown instruction: '0x0013: UNKNOWN(0x54E5)'
            r0 = r843
            r2 = r0
            int r3 = r3 * r7
            int r3 = r3 % r6
            int r2 = r2 + 1
            goto L11
            r7 = 0
            int r2 = r6 + (-1)
            if (r7 >= r2) goto L2d
            // decode failed: Unknown instruction: '0x0022: UNKNOWN(0x52E5)'
            r0 = move-result
            // decode failed: Unknown instruction: '0x0024: UNKNOWN(0x53E5)'
            r0 = r836
            r1867 = r770
            int r7 = r7 + 1
            goto L1e
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r6 = new com.google.zxing.pdf417.decoder.ec.ModulusPoly
            int[] r7 = new int[r1]
            r7[r0] = r0
            r6.<init>(r5, r7)
            // decode failed: Unknown instruction: '0x0036: UNKNOWN(0x56E8)'
            r0 = 33031714(0x1f80622, float:9.110961E-38)
            int[] r7 = new int[r1]
            r7[r0] = r1
            r6.<init>(r5, r7)
            // decode failed: Unknown instruction: '0x0041: UNKNOWN(0x56E8)'
            return r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusGF.<init>(int, int):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0001: UNKNOWN(0x02E3), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.add(int, int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0001: UNKNOWN(0x02E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    int add(int r1, int r2) {
        /*
            r0 = this;
            int r1 = r1 + r2
            // decode failed: Unknown instruction: '0x0001: UNKNOWN(0x02E3)'
            r0 = 1125899924611508(0x40000010f21b4, double:5.562684734057955E-309)
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusGF.add(int, int):int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0004: UNKNOWN(0x12E5), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.buildMonomial(int, int):com.google.zxing.pdf417.decoder.ec.ModulusPoly
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0004: UNKNOWN(0x12E5)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    com.google.zxing.pdf417.decoder.ec.ModulusPoly buildMonomial(int r2, int r3) {
        /*
            r1 = this;
            if (r2 < 0) goto L14
            if (r3 != 0) goto L7
            // decode failed: Unknown instruction: '0x0004: UNKNOWN(0x12E5)'
            r0 = 47710737(0x2d80211, float:3.1739534E-37)
            r1 = r8739
            float r2 = (float) r0
            r0 = 0
            r2[r0] = r3
            com.google.zxing.pdf417.decoder.ec.ModulusPoly r3 = new com.google.zxing.pdf417.decoder.ec.ModulusPoly
            r3.<init>(r1, r2)
            return r3
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusGF.buildMonomial(int, int):com.google.zxing.pdf417.decoder.ec.ModulusPoly");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.exp(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    int exp(int r2) {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            r0 = r580
            switch-data {131072->0x10080006, 1->0x8120002, 116785152->0x2130728, 196614->0x2e360019, 283443200->0x8d80009, 1114128->0xfd8010e, 131072->0x2e12010f, 1->?, 117047296->0x10e08d8, 196614->0x80f0391, 283312128->0x1600022, 983064->0xc100244, 131072->0x34822282, 1->0xa4b3070, 117309440->0x22120420, 196614->0x201004d, 283443200->0x2223012, 1114132->0x5440160, 327680->0x55820d10, 65538->0xa4b3070, 117571584->0x24d0452, 1441798->?, 70778880->0xa0013, 820314128->0x60335, 836960264->0x20710012, 853868568->0x10fba, 71565324->0xc0111, 1102119938->0x60003, -16711208->0x7e30000, 16778308->0x400006, 69338127->0x10e90000, 275776056->0x90011, 266013->0x10e9060a, 197671->0x90014, 65538->0x13070a, 117964800->0x8230008, 851974->0x56202a5, 37224448->?, 283443207->0x72016101, 38010892->?, 34537984->0xe050677, 38470178->0xc0000, 255594608->0x13a10162, 36110338->0xe013071, 327680->0x40120108, 3->0x80146, 118358016->0x100138, 1572870->0x80a46, 54001664->0xb10e9, 70844438->0xa0a000a, 304611331->0xa46ab87, 532709->0x10e90008, 795109->0xa000c, 50398020->?, 67175492->?, 618873776->0x13a40562, 81264664->0x61019007, 1135935236->0x6777201, 50332484->0x0e05, 51512079->0xa62090c, 262927->0x307113a2, 3->0xa980e01, 118751232->0xc0811, 393222->0x0003, 283312128->0x7f30000, 45088792->0x390006, 45363889->?, 459279->0x2120112, 327683->0x4120312, 119144448->0xb0235, 3735558->0x2090544, 275775488->0x54453b0, 266087->0x54b0020a, 3694625->0x10202d8, 1172832303->0x215f628, 1696661516->0x43357f80, 87494674->0x20f0003, 17956902->0x44823382, 17171012->0x40304a9, 2163257->0x40b0ba8, 1379209746->0x1350512, 54788105->0x644001b, 54067718->0x7440109, 47710213->0x7782010a, -131596030->0x40707a8, 610867->0x82d6682, 42272035->0x83d0706, 17105227->0x76c70004, 542184->0x6a70328, 632356878->0x72d0607, 42292515->0x73d0b06, 542184->0x20f0003, 542181->0x1d865c6, 1349603361->?, 354815882->0x50f35c9, 1189609486->0x30000, 917512->0x10003, 38470946->0x8030000, 255594608->0x80006, 86441989->0x10700000, 655360->0x0f67, 327682->0x801e8, 120324096->0xc02e8, 5439494->0x2000e, -2132475904->0x0001, -1847263220->0x80b0000, 552140812->0x30006, 1048577->0x10e50000, 3670026->0x110008, 283705410->0x20000, 524303->0x0001, 3670026->0x80f0000, 152109059->0x30006, 987369->0x10e50000, 655369->0x11000c, 196664->0x80000, -2132473839->0x20003, -1713045496->0x8130000, 18939912->0x290006, 557290017->0x10700000, 117899269->0x50f67, 2030538759->0x2b96023, 287543585->0x850e8, -1843330427->0x850e5, 850461473->0x1120021, 1383138066->0x140135, 825823114->0x852e5, -1809767679->0x1fc0322, 1262389->0x40704d8, 820453->0x110404da, 33752465->0x10404d8, 83887428->0xe0e2070, 50923076->0x34d0043, 733417->0x1d80102, 67765844->?, 50398283->0x110707da, 16974808->0x1457e6, 153283880->0x1056e6, -2132475400->0x56e6f612, 812646412->0xe000c, 17370615->0x30000, 153225489->0x0001, 1770059->0x8210000, 3016->0x70006, 255664240->0x20e50000, 153550857->0x21e30008, 262144->0x46000c, 2->0x110100, 121700352->0x20000, 589830->0x0001, 551878656->0x8250000, 18939912->0x70006, -16711208->0x10e30000, 54800817->0xd8000c, 51314944->0x10e60100, 131072->0x000c, 1->0x20000, 122028032->0x10002, 393222->0x8290000, 283443200->0xb0006, 2162696->0x10700000, -16777000->0x0f67, 196623->0x2811123, 1->0x801e8, 122290176->0x1e60112, 655366->0xe000c, 551878656->0x40000, 17956872->0x0003, 16777284->0x8300000, 262201->0x60006, 987154->0x10e50000, 459023->0x338d0008, 196610->0x200034f, 122552320->0x60000, 2883590->0x30003, 104398848->0x8360000, 1457848329->0x100006, 283705356->0x120000, 393232->0xe5035, 101778956->0xc31e3, 104009746->0x10102d8, 85000195->0xc32e6, 544997->0xe113070, 19071009->0xd80413, 34734725->?, 1114677->0x60000, 807909->0x0002, 546021->0x83c0000, 33817668->0x170006, 1257705->0x40e50000, 50987008->0x210008, 33620811->0x5000092, 16909016->0x2810023, 102953000->0x2210112, 1357185528->0xd2135, 812646412->0x842e5, 17174007->0x5010393, 919057->0x3020248, 196610->0x100024f, 123207680->0x10101d8, 6029318->0x11f328, -1058734080->0x60000, -773521396->0x30000, 552140812->0x8430000, 1048577->0x420006, 3670026->0x220000, 283705419->0x11201fd, 786447->0x1c4021b, 3735562->0x30700000, 283705406->0x1200e13, 851983->0x13ae0069, 3670026->0x1fd0022, 908591107->0x31b1212, 573669->0x0d96, -572194527->0xe133070, -769589240->0x690230, 33620880->0x2213b1, -16579624->0x231201fd, 42283811->0x2e2041b, 85066770->0x30700000, 2037045->0x3400e13, 83887684->0x13af0069, 657786642->0x1fd0022, 143654935->0x51b3412, -907737339->0x0c04, 172228620->0xe133070, 189007875->0x690450, 820578061->0x401213b0, 191430675->0x2ba0023, 820579082->0x13ae0562, 195624971->0x100054d, 155912458->0x13b10162, 131598339->0x200014d, -366477049->0x13af0162, 17106392->0x300014d, 220389928->0x13b00162, -1058733576->0x400014d, 812646412->0x13ad0069, 51187191->0x30000, -840626927->0x30003, 283705356->0x84d0000, 851984->0x40006, 219221260->0x30700000, 38472994->0x2100f2e, 197656603->0x20000, 544210944->0x20001, 855869->0x8530000, 462119->0x90006, 196611->0x1c0000, 124583936->0x207101fd, 3211270->0x100f30, 87687168->0x11f010c, 104398891->0x11101fd, 1172635657->0x10000, 283705356->0x0000, 327696->0x8580000, 85001484->0x90006, 540901->0x620000, 95420449->0x10e913ad, 42292515->0x0000, 20250898->0x1f000c, 1122304017->0x1102ba, 1139081228->0x20000, 54788104->0x0001, 820576515->0x85c0000, 103940115->0x30006, 38470154->0x10e30000, 30933253->0xf0008, -265813759->0x20000, 33031714->0x0001, 803045->0x8600000, 234303600->0x30006, 101778694->0x10e30000, 38470946->0xf000c, 255594608->0x20000, 86441989->0x0001, 262144->0x8640000, 131074->0x30006, 125501440->0x10e30000, 2293766->0xf0010, 551878656->0x20000, 837091340->0x0001, 552140812->0x8680000, 1048577->0x30006, 3670026->0x10e30000, 283705362->0xf0014, 196623->0x40000, 3670026->0x0000, 34668547->0x86c0000, 1249513->0x15f20006, 51118083->0x30120000, 729321->0x2d20023, 51118130->0x3a10113, 52560657->0x2851223, 1770059->0x190226, 3016->0x3120000, 255664240->0x300024d, 52887555->0x2851223, 131072->0x7570226, 0->0x13120000, 126222336->0x300024d, 6553606->0x2851123, 1074921472->0xe950126, 42271011->0x22120000, 2031910->0x200014d, 23658496->0x13b60069, 2298785->0x3000000, 2491013->0x3a10004, 36->?, 329384041->?, 524307->?, 42270755->?, 2555942->?, 6881280->?, 1250211->?, 2293769->?, 2491013->?, 50->0x50400001, 329515113->?, 50331648->0x50200001, 262148->?, 0->?, 262144->?, 65536->?, 327680->?, 50331648->?, 262148->0x58c00001, 393216->?, 131072->0x58600001, 458752->0x5dc00001, 196608->?, 50331648->?, 524292->0x5ce00001, 524288->?, 65536->?, 65536->0x5c700001, 65536->?, 65536->0x5ef00001, 65536->?, 65536->0x5e780001, 196608->?, 50331648->0x5f7c0001, 589828->?, 458752->?, 65536->?, 65536->?, 196608->?, 65536->?, 65536->?, 65536->?, 131072->?, 65536->0x48400001, 393216->?, 3->?, 126681088->0x48200001, 917510->?, 1179648->0x48100001, 271929633->?, 21233675->?, 38141957->?, 38600708->0x4cc00001, 14156035->?, -181927680->?, 262144->0x4c600001, 196611->?, 127270912->?, 2031622->0x4c300001, 283705344->?, 65547->0x4ee00001, 544276748->?, 1248771->?, 275907084->0x4e700001, 135142->?, 3670026->0x4e380001, 283705357->?, 65548->0x4f780001, 283705612->?, 65557->0x4f3c0001, 235085937->0x4f1e0001, 34340883->?, 33162018->?, 235417712->?, 51446291->?, 1048576->?, 327687->?, 128122880->0x44400001, 7602182->?, -266272768->?, 1081147666->0x44200001, 270471097->?, 820576274->0x44100001, 195624974->0x44080001, 37224970->0x46c00001, 171769869->?, 47710219->?, 856817920->0x46600001, 405557->?, -16119080->?, -265805823->0x46300001, -1560158175->?, 219337217->0x46180001, 171770900->0x460c0001, 85212887->0x47700001, 1061997773->?, 387065362->0x47380001, 3983925->?, 930025->0x471c0001, 134876073->0x47bc0001, 534578->?, 219087940->?, 72053936->?, 740822287->0x42400001, -16774952->?, 2329907->?, 235352177->0x42200001, 84542959->?, 67437614->?, 590907->0x42100001, 42297635->?, 17367883->0x42080001, 118032971->?, 71567633->0x43600001, 88342799->?, 1420822287->?, 81281968->0x43300001, 1416757005->?, 527372170->0x43180001, 68092235->?, 219087179->0x430c0001, -15921704->0x43060001, 232260392->?, 122355981->0x438e0001, 48172303->0x41400001, 181928194->?, -1121451766->?, 221474993->0x41200001, 812711954->?, 99552775->?, 154011914->0x41100001, 154862601->?, 1763901450->0x41080001, 55247493->?, 2058420489->0x41040001, 118032971->0x41b00001, 152176913->0x41980001, 1509649->0x418c0001, 458758->0x40a00001, 129761280->?, 13631494->?, 131072->?, 1091698706->0x40820001, 44372259->?, 1444104->?, 706974241->?, 184681093->?, 202506260->?, 188030226->?, 101843013->?, 1114632->?, 1377026->?, 84063233->0x28400001, 117964819->?, -1475936234->0x28200001, 235145079->?, 34340866->?, 3211832->?, 188558855->0x2cc00001, 198705175->?, 101908235->?, 1114632->0x2c600001, 1377026->?, 84063233->0x2c300001, 117964819->0x2c180001, -1475936234->0x2ee00001, 235145079->?, 34340866->?, 197176->0x2e700001, -609162712->?, 23069218->0x2e380001, 202244932->0x2e1c0001, -1266535550->0x2f780001, 172699760->?, 38601778->0x2f3c0001, 35785729->0x2fbe0001, 54788448->?, 864161038->?, 172699760->?, 38601778->?, 303172865->?, 198706472->?, -1171782389->?, 64487954->?, 37224715->?, 772931696->?, 42328611->?, 201393222->?, 725225->?, 67764228->?, 72041607->?, 71699458->?, 283708673->?, 262155->?, 1149699082->?, 218235979->?, 135176->?, 135413505->?, 3739445->?, 202376004->?, 34080274->0x6c400001, -201261039->0x24200001, 1246466->?, 1443592->?, -1475899903->0x6c200001, 235145079->?, 34340866->0x6c100001, 1901112->0x26c00001, 202376004->?, 201458756->?, 275858353->0x6ec00001, 200529->0x26600001, 1410466570->?, 1131317->?, 219153220->0x6e600001, 218236228->?, 275862449->?, 200529->0x6e300001, 1127547658->0x26180001, }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusGF.exp(int):int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.getOne():com.google.zxing.pdf417.decoder.ec.ModulusPoly
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    com.google.zxing.pdf417.decoder.ec.ModulusPoly getOne() {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            return r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusGF.getOne():com.google.zxing.pdf417.decoder.ec.ModulusPoly");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.getSize():int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    int getSize() {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            r0 = 281483566645263(0x100020000000f, double:1.390713601482894E-309)
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusGF.getSize():int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.getZero():com.google.zxing.pdf417.decoder.ec.ModulusPoly
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    com.google.zxing.pdf417.decoder.ec.ModulusPoly getZero() {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            r0 = 17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusGF.getZero():com.google.zxing.pdf417.decoder.ec.ModulusPoly");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x30E5), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.inverse(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x30E5)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    int inverse(int r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L10
            // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x30E5)'
            r0 = r12771
            r0 = 288798016210219749(0x4020444000c32e5, double:2.310939208759813E-289)
            int r1 = r1 - r4
            int r1 = r1 + (-1)
            r4 = r0[r1]
            return r4
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusGF.inverse(int):int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x10E5), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.log(int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x10E5)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    int log(int r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L7
            // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x10E5)'
            r0 = move-result
            r2 = r0[r2]
            return r2
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusGF.log(int):int");
    }

    /*  JADX ERROR: Dependency scan failed
        java.lang.IllegalArgumentException
        	at java.nio.Buffer.position(Buffer.java:244)
        	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
        	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
        	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:104)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:88)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInstructions(UsageInfoVisitor.java:82)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processMethod(UsageInfoVisitor.java:67)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processClass(UsageInfoVisitor.java:56)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.init(UsageInfoVisitor.java:41)
        	at jadx.core.dex.nodes.RootNode.runPreDecompileStage(RootNode.java:270)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0005: UNKNOWN(0x20E5), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.multiply(int, int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0005: UNKNOWN(0x20E5)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x000E: UNKNOWN(0x24E3), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.multiply(int, int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000E: UNKNOWN(0x24E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0014: FILL_ARRAY_DATA_PAYLOAD, method: com.google.zxing.pdf417.decoder.ec.ModulusGF.multiply(int, int):int
        jadx.plugins.input.dex.DexException: Unexpected element size in FILL_ARRAY_DATA_PAYLOAD: 783
        	at jadx.plugins.input.dex.insns.DexInsnFormat$30.decode(DexInsnFormat.java:345)
        	at jadx.plugins.input.dex.sections.DexCodeReader.decode(DexCodeReader.java:96)
        	at jadx.plugins.input.dex.insns.DexInsnData.decode(DexInsnData.java:46)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:49)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    int multiply(int r3, int r4) {
        /*
            r2 = this;
            if (r3 == 0) goto L16
            if (r4 != 0) goto L5
            goto L16
            // decode failed: Unknown instruction: '0x0005: UNKNOWN(0x20E5)'
            r0 = r8677
            r0 = move-result
            r3 = r1[r3]
            r4 = r1[r4]
            int r3 = r3 + r4
            // decode failed: Unknown instruction: '0x000E: UNKNOWN(0x24E3)'
            r0 = 235387525181736152(0x34443b4ff0404d8, double:6.345848549149315E-293)
            // decode failed: Unexpected element size in FILL_ARRAY_DATA_PAYLOAD: 783
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusGF.multiply(int, int):int");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: com.google.zxing.pdf417.decoder.ec.ModulusGF.subtract(int, int):int
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:103)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    int subtract(int r2, int r3) {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            r0 = 148340285694345904(0x20f02b432b102b0, double:9.261129408163103E-299)
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.ec.ModulusGF.subtract(int, int):int");
    }
}
