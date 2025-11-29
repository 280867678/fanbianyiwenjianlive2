package android.support.constraint.motion;

import android.content.res.TypedArray;
import android.util.SparseIntArray;
import java.util.HashMap;

/*  JADX ERROR: NullPointerException in pass: ExtractFieldInit
    java.lang.NullPointerException
    */
/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public class KeyPosition extends KeyPositionBase {
    static final int KEY_TYPE = 2;
    static final String NAME = "KeyPosition";
    private static final String PERCENT_X = "percentX";
    private static final String PERCENT_Y = "percentY";
    private static final String TAG = "KeyPosition";
    public static final int TYPE_CARTESIAN = 0;
    public static final int TYPE_PATH = 1;
    public static final int TYPE_SCREEN = 2;
    float mAltPercentX;
    float mAltPercentY;
    private float mCalculatedPositionX;
    private float mCalculatedPositionY;
    int mDrawPath;
    int mPathMotionArc;
    float mPercentHeight;
    float mPercentWidth;
    float mPercentX;
    float mPercentY;
    int mPositionType;
    String mTransitionEasing;

    /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x50E3), method: android.support.constraint.motion.KeyPosition.calcCartesianPosition(float, float, float, float):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x50E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x000D: UNKNOWN(0x50E3), method: android.support.constraint.motion.KeyPosition.calcCartesianPosition(float, float, float, float):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000D: UNKNOWN(0x50E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0019: UNKNOWN(0x52E3), method: android.support.constraint.motion.KeyPosition.calcCartesianPosition(float, float, float, float):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0019: UNKNOWN(0x52E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0025: UNKNOWN(0x53E3), method: android.support.constraint.motion.KeyPosition.calcCartesianPosition(float, float, float, float):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0025: UNKNOWN(0x53E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0030: UNKNOWN(0x51E3), method: android.support.constraint.motion.KeyPosition.calcCartesianPosition(float, float, float, float):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0030: UNKNOWN(0x51E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0033: UNKNOWN(0x0800), method: android.support.constraint.motion.KeyPosition.calcCartesianPosition(float, float, float, float):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0033: UNKNOWN(0x0800)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x003A: UNKNOWN(0x56E6), method: android.support.constraint.motion.KeyPosition.calcCartesianPosition(float, float, float, float):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x003A: UNKNOWN(0x56E6)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0044: UNKNOWN(0x56E6), method: android.support.constraint.motion.KeyPosition.calcCartesianPosition(float, float, float, float):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0044: UNKNOWN(0x56E6)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    private void calcCartesianPosition(float r6, float r7, float r8, float r9) {
        /*
            r5 = this;
            float r8 = r8 - r6
            float r9 = r9 - r7
            // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x50E3)'
            r0 = r113[r16]
            if (r15 != 0) goto L5
            r0 = move-result
            r1 = 0
            if (r0 == 0) goto Ld
            r0 = 0
            goto Lf
            // decode failed: Unknown instruction: '0x000D: UNKNOWN(0x50E3)'
            r0 = r227[r82]
            if (r0 < r0) goto L1081
            if (r15 != 0) goto L14
            r2 = move-result
            if (r2 == 0) goto L19
            r2 = 0
            goto L1b
            // decode failed: Unknown instruction: '0x0019: UNKNOWN(0x52E3)'
            if (r0 < r0) goto L53fd
            r113[r16] = r0
            if (r15 != 0) goto L21
            r3 = move-result
            if (r3 == 0) goto L25
            r3 = 0
            goto L27
            // decode failed: Unknown instruction: '0x0025: UNKNOWN(0x53E3)'
            r227[r84] = r0
            int r0 = (r113 > r16 ? 1 : (r113 == r16 ? 0 : -1))
            if (r15 != 0) goto L2e
            r4 = move-result
            if (r4 == 0) goto L30
            goto L32
            // decode failed: Unknown instruction: '0x0030: UNKNOWN(0x51E3)'
            int r0 = (r168 > r0 ? 1 : (r168 == r0 ? 0 : -1))
            // decode failed: Unknown instruction: '0x0033: UNKNOWN(0x0800)'
            float r6 = r6 + r0
            float r1 = r1 * r9
            float r6 = r6 + r1
            int r6 = (int) r6
            float r6 = (float) r6
            // decode failed: Unknown instruction: '0x003A: UNKNOWN(0x56E6)'
            if (r0 == 0) goto L8e3
            r2 = r34758
            float r9 = r9 * r3
            float r7 = r7 + r9
            int r6 = (int) r7
            float r6 = (float) r6
            // decode failed: Unknown instruction: '0x0044: UNKNOWN(0x56E6)'
            if (r0 > 0) goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.KeyPosition.calcCartesianPosition(float, float, float, float):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0003: UNKNOWN(0x31E3), method: android.support.constraint.motion.KeyPosition.calcPathPosition(float, float, float, float):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0003: UNKNOWN(0x31E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    private void calcPathPosition(float r4, float r5, float r6, float r7) {
        /*
            r3 = this;
            float r6 = r6 - r4
            float r7 = r7 - r5
            float r0 = -r7
            // decode failed: Unknown instruction: '0x0003: UNKNOWN(0x31E3)'
            r0 = r168[r2]
            r9414 = r13027
            r168[r0] = r0
            switch-data {3683558->0x0002, 17237928->?, 111703494->0x30005, 1707475462->0x15b0000, 3945958->0x1110cc4, 393216->0x10000, 3->0x0001, -1585709056->?, 1245189->0x30005, 1179648->0x520000, 1149371569->0xf0cd4, 4731363->0x20000, 17040552->0x0002, 616956546->?, 3683558->0x30005, 1417807281->0x1590000, 17040552->0x10f0cd4, 887497926->0x10000, 60->0x0001, 131072->?, 2->0x30005, 0->0x520000, 65536->0xf0cd2, 0->0x20000, 589824->0x0002, 327687->?, -1585250304->0x30005, 1310725->0x1590000, 551747584->0x10f0cd2, 286392364->0x10000, 856114->0x0001, 271720722->?, 1483735046->0x30005, 1985086157->0x550000, 812646400->0xf0cd0, 70386384->0x20000, 1483735040->0x0002, 1985086158->?, 131072->0x30005, 1->0x15c0000, -1584267264->0x10f0cd0, 196613->0x10000, 283312128->0x0001, 983096->?, 131072->0x30005, 1->0x520000, -1584005120->0xf0cd5, 196613->0x20000, 283312128->0x0002, 983100->?, 917504->0x30005, 65543->0x1590000, -1583677440->0x10f0cd5, 3276805->0x50000, 283705344->0x20004, 655371->?, 283706122->0x260005, 655372->0x106e0000, 283706378->0x3095c, 720907->0x82000a, 283706634->0xc2059, 720908->0x953106e, 1879508490->0xa0003, -1845395199->0x20590082, 1312746->0x106e0009, 2028142592->0x30958, -1933115336->0x82000a, 256905329->0xa2059, 134873100->0x95b106e, 1101007125->0xa0003, 151521326->0x20590082, 985147->0x438000b, 3963107->0x106e0009, 275877319->0x30959, 855888->0x206e030c, 137234442->0x23002d, 138086664->0x20000, 403832836->0x0002, 135399439->0x0000, 264207->0x10000, 131075->0x0000, -1582694400->0xd0000, 655365->0x40003, 6422528->?, 820578849->0x27e0005, 3276907->?, 544277004->0x1600cd2, 2163401->0x12120beb, 983040->0x10320312, 8->?, -1582235648->0x390cd3, 2228229->0x106e0010, 1893924864->0xc095a, 286392364->0x1f000c, 1314866->?, 271720722->0x206e0cd2, 1879506957->0x100975, -1576562425->?, -1006521599->?, -435694329->?, 1640426->?, 0->0x40700cd0, 1771754->0x410a0320, 7->0xcd1a054, -1861783545->0xcd0a155, -1291738617->0x3204070, -720911359->?, 132834823->?, 26->0x206e0cd1, 851968->0x100042, 7->0x38000a, -1581252608->?, 4521989->0x380cc7, 283705344->?, 458763->0x10120cc7, 283705354->0x120228, 458764->0xccca155, 283707146->0x60138, 524299->0xccca35c, 283705610->0x2281112, 524300->?, 29820938->0x12010cca, 34764999->0x16280112, 34276166->0xcc7a055, 481100827->0x60039, 353501184->0xcc7a25c, 1835832->0x2281012, 34278214->?, 73961->0x1380cca, 185204916->?, 723768->0x11120cca, 432605639->0x1120228, 34343243->0xccca25c, -1966507321->0x14010212, 84675147->0x7c0029, 164043048->0xcc7a055, 155916745->0x380112, 2059863308->?, 172722889->0x4a70ccd, 271057420->?, 34276429->0x5c70cc8, 432605639->0x50404a8, 34343243->0x104002e, 481167643->0x16003b, 156041216->0xcc7a35c, 2059863307->0x12281012, 172722889->0xccda052, 1292->0xb00a7, 1245184->0xf501071, 262151->0xa0000, -1579679744->0xcd6a452, 6619141->0x400002d, 283705344->0x4003d, 851979->0xcc7a25c, 283705354->?, 851980->0x4380cca, 283705610->?, 917515->0x5a70ccd, 283705866->?, 917516->0x46c70cc8, 46596874->0x50606a8, 612963271->0x106042e, 1081161353->0x1a043b, 1985220437->0x105042e, 1150026763->0x16043b, 387073417->0xccaa35c, 152569874->0x12281412, -350469331->0xccda452, 1058682594->0x40b04a7, 151325488->0xf501071, 1051451->0x40a0004, 338100322->0xcd6a552, 343539995->0x504042d, 552140800->0x4043d, 1048620->0xccaa25c, 4915218->?, 4917266->0x5380ccc, 1810->?, 1137263305->0x6a70ccd, 17826215->?, 16909736->0x57c70cc8, 983207->0x60707a8, 50333352->0x107052e, 1170826695->0x19053b, 131752->0x106012d, 16974760->0x15013d, 1120481990->0xccca35c, 135331910->?, 481100059->0x1a70ccd, 3670016->0x1071010b, 4587535->0x10f50, 552142865->?, 65537->0x12d0cd6, 3670026->0x13d0501, 38469650->?, 88803346->0x2120ccc, 203949842->0xcc8ab59, 135332173->0x60439, 481165339->0x40039, 5046272->0xd0238, 38471441->0x95a106e, 88803346->0x10c000c, 1810->0x8a011f, 720896->0xcd4a552, 8->0x3d4406e, -1577713664->?, 5046277->0x1600cd5, 283705344->0x1b330beb, 327691->0xd280003, 790761->0x95a106e, 283705349->0xb0c000c, 393227->0x8a0b1f, 790761->0xcd5ac52, 283705350->0x975206e, 262390->0xc0c00cb, 69141516->0x57c0b1b, 283705653->0x11b0000, 262444->0x063f, 283706634->0x29051b, 262339->0x61b0000, 101843978->0x0076, 101253190->0x7d6071b, 481100059->0x4380000, 303169536->?, 1835064->0x4380cce, 101255494->?, 73961->0x4390cc9, 151650449->0x106e003d, 723256->0xc0f69, 1472812418->?, 101320523->0x39230cce, 1221149826->0x306e02c6, 34211915->0x9840f29, 1434589480->?, 122378185->0x2d280cc9, 1149370890->0x25a0422, 139151561->0xf821070, 271058442->0x206e0004, 101253453->0xb40f88, 1472812418->0xccea854, 101320523->0xf88206e, 481166619->0x206e0084, 88932352->0x640f88, 1149370889->0xf69106e, 139151561->0x80c000c, 522->0xf2b106e, 262144->0x80c0008, 3->0xf88206e, -1575878656->0x206e0084, 12451845->0x540f88, 283705344->0x2011071, 131076->0x80c000c, 2883594->0xf88206e, 138->0x106e0084, 1789480->0x40f89, 7342->0x2071040c, 73961->0x470934, 34209794->0xcc9a454, 4588088->0x2c83823, 1143497234->0xf9a306e, 481099803->0x2d2808c4, 552140800->0x25a0422, 131073->0xf821070, 37224970->0x206e0004, 1376911419->0x140f88, 1784104->0xccea854, 7871->0xf88206e, 73961->0x206e0084, 34209794->0x640f88, 3146296->0xf69106e, 774390290->0x80c000c, 345571355->0xf2b106e, 552140800->0x80c0008, 131073->0xf88206e, 37224970->0x206e0084, 303169573->0x540f88, 1778472->0x2011071, 7339->0x80c000c, 73961->0xf88206e, 34209794->0x106e0084, 1704504->0x40f89, 405287442->0x2071040c, 481034267->0x470934, 552140800->0x790238, 131073->0xccfa254, 37224970->0x750238, 571605007->0xccba254, 1772840->0x3d0239, 8081->0xf69106e, 73961->0x20c000c, 34209794->0xccfa454, 262712->0x2c63823, 36176402->0xf29306e, 36434450->0x20c0842, 86->0xccba25b, 552153896->0x2222d28, 3211282->0x1070025a, 317063690->0x20f82, 740819020->0xf88206e, 1188073->?, 34209841->0x206e0ccf, 4723430->0x420f88, 552150312->0xf88206e, 3211282->0x106e0062, 317063690->0xc0f69, 317063236->0x106e040c, 472383552->0x40f2b, 1188073->0x206e040c, 34209841->0x420f88, 4199142->0xf88206e, 552146216->0x10710052, 3211282->0xc0201, 317063690->0x206e040c, 237502532->0x420f88, 1253609->0xf89106e, 34209841->0x20c0002, 2364134->0x9342071, 283707176->?, 196615->0x34230ccb, 317194764->0x306e02c8, 7471136->0x4c20f9a, 33554432->0x2222d28, -2099249145->0x1070025a, -1132358670->0x20f82, -640893745->0xf88206e, -1014381736->?, 1225051828->0x206e0ccf, 615773200->0x420f88, 615782788->0xf88206e, 4594052->0x106e0062, 3866624->0xc0f69, 3145728->0x106e040c, 2424832->0x40f2b, 1703936->0x206e040c, 983040->0x420f88, 262144->0xf88206e, 16777216->0x10710052, 7->0xc0201, 3145728->0x206e040c, 2686976->0x420f88, 2228224->0xf89106e, 1769472->0x20c0002, 1179648->0x9342071, 720896->0x380027, 262144->?, 131072->0x380cc4, 65537->?, -1574699008->0x390cc6, 524293->0x106e003d, 275775488->0xc0f69, 66088->?, 199950432->0x34230cc4, 1839334->0x306e02c6, 131072->0x4200f29, 2->?, 0->0x2d280cc6, 65536->0x25a0022, 0->0xf821070, 196608->0x206e0000, 65536->0xb00f88, -1574371328->0xcc4ab54, 11337733->0xf88206e, 2228224->0x206e00b0, 275775786->0x600f88, 2368->0xf69106e, 211681385->0xb0c000c, 211681378->0xf2b106e, 170852704->0xb0c000b, 820580882->0xf88206e, 34603019->0x206e00b0, 211681378->0x500f88, 170918240->0x2011071, 820584978->0xb0c000c, 34603019->0xf88206e, 211681378->0x106e00b0, 170983776->0x0f89, 820593170->0x20710b0c, 34603019->0xb70934, 211681378->0xcc6ab54, 171049312->0x2c83023, 820597266->0xf9a306e, 34603019->0x2d2800cb, 211681378->0x25a0b22, 171114848->0xf821070, 820601362->0x206e000b, 34603019->0x1b0f88, 211681378->0xcc4a054, 171180384->0xf88206e, 820605458->0x206e000b, 34603019->0x6b0f88, 211681378->0xf69106e, 171835744->0xc000c, 524819->0xf2b106e, 733417->0xc0000, 6423056->0xf88206e, 23071902->0x206e000b, 34802237->0x5b0f88, 820576265->0x2011071, 34603019->0xc0c000c, 211681378->0xf88206e, 171704672->0x106e00cb, 655891->0xb0f89, 733417->0x20710b0c, 6423056->0xb70934, 23071902->0x11c0000, 34802234->0xe0000, 820576268->0x1570001, 34603019->0x70000, 211681378->0x1950006, 171508064->0xe0000, 852499->0x1d0000b, 733417->0x70000, 6423056->0x20e0010, 23071902->0xe0000, 34802229->0x2490015, 820576270->0x70000, 34603019->0x106001a, 211681378->0x2ab04d3, 171311456->?, 983571->0x4d30102, 733417->?, 6423056->0x103d804, 23071902->0x49d04d3, 34802231->?, 820576272->0x20004, 34603019->0x0002, 211681378->0x0000, 171442528->0x10000, 1114643->0x0000, 733417->0x20000, 6423056->0x0001, 23071902->?, 34802235->0x30005, 820576274->0x10520000, 34603019->0xf0cc5, 211681378->0x40000, 172032352->0x30003, 1311251->?, 733417->0xa0005, 6423056->0x620000, 23071902->0x306e0a43, 34802240->0x32000c, 820576277->0x3071030c, 34603019->0x231030d, 211681378->0x30000, 172097888->0x0003, 1245715->0x0000, 733417->0x10000, 528->0x0000, 65536->0x60000, 65537->0x0000, -1572798464->?, 262149->0x190005, 275775488->0x1b0000, 3943->0x1cc0, 196608->0x202a011b, 65537->0x21b0000, -1572470784->0x202f, 3342341->0x200d031b, 275775488->0x41b0000, 131624->0x1782, 552005650->0x1ca6051b, 1376296->0x6250000, 551976896->0x02ca, 551944240->0x69000c, 551944244->0x0cea, 551944252->0x40000, 551944256->0x10001, 551944260->?, 551944272->0x3f0005, 551944264->0x10700000, 551944268->0x30f67, 551944276->0x3f800015, 551944280->0x2830e6, 551944284->0x31e60112, 17956920->0x31eb0020, 2892262->0x2120074, 6562022->0x2c32e6, 551944210->0x4832e6, 806486112->0x4c32e6, 1581286->0x5032e6, 40960034->0x5430e6, 265293936->0x5830e6, 552075264->0x7fc00015, 8->0x3830e6, 65536->0x3c30e6, 1->0x5c32e6, -1571028992->0x6032e6, 196613->0x6432e6, 14876672->0x1831e6, 983088->0x3430e6, 131072->0x4030e6, 2->0x2740022, -1570701312->0xfdc1070, 196613->0x30e80000, 31850496->0x31e60008, 17760304->0x13001c, 65536->0x1230012, 1->0x31e80283, -1570308096->0x230014, 196613->0x30e80283, 14876672->0x0010, 983092->0x60000, 131072->0x10003, 2->?, -1569980416->0x2b0005, 196613->0x10710000, 31981568->0x40f39, 17891356->0x1112000a, 131072->0x390212, 2->0x10710018, -1569587200->0x50f39, 196613->0x38000a, 31850496->0x10280003, 17760308->0x107154c7, 65536->0x40f50, 1->0x514040a, -1569193984->0x358637bd, 196613->0x504042d, 14876672->0x3043d, 983116->0x1120228, 131072->0x1071010f, 2->0x40f39, -1568866304->0x1071040a, 196613->0x50f39, 31850496->0x5432050a, 17760332->0x2280003, 65536->0x10f0112, 1->0x70000, -1568473088->0x20002, 196613->?, 14876672->0x910005, 983120->0x60e50000, 131072->0x1e30014, 2->0x51e60008, -1568145408->0xe30020, 196613->0x50e6000c, 31850496->0x380024, 17760336->0x50e30008, 65536->0x390020, 1->0x120004, -1567752192->0x60e50528, 196613->0xe30014, 14876672->0x50e60010, 983124->0x60e50028, 131072->0x1ef0018, 2->0x51eb0034, -1567424512->0x1a20074, 196613->0x51e60008, 31850496->0x1e3002c, 17760340->0x51e6000c, 65536->0x1e30048, 1->0x51e60010, -1567031296->0x1e3004c, 196613->0x51e60014, 14876672->0x1e30050, 983128->0x51e60018, 131072->0x1e30054, 2->0x51e6001c, -1566703616->0x1e30058, 196613->0x51e60020, 31850496->0x1e30038, 17760344->0x51e60024, 65536->0x1e3003c, 1->0x51e60028, -1566310400->0x1e3005c, 196613->0x51e6002c, 14876672->0xe30060, 983132->0x50e60030, 131072->0x60e50064, 2->0xe50010, -1565982720->0x10710008, 196613->0x0564, 31850496->0x50e8000c, 17760348->0x60e5000c, 65536->0x1e30010, 1->0x51e6001c, -1565589504->0xe30034, 196613->0x50e60010, 14876672->0x60e50018, 983096->0xe30014, 131072->0x50e60014, 2->0x60e50040, -1565261824->0x10e9000c, 196613->0x0011, 31850496->0x1072000c, 17760312->0x0ff7, 65536->0x1072000c, 1->0x0fd9, -1564868608->0x138010a, 196613->0x1072001e, 14876672->0x0fda, 983100->0x11f010c, 131072->0x62e50259, 2->0x20e9000c, -1564540928->0x12000f, 196613->0x21f020c, 31850496->0x10e9002d, 17760316->0x2000c, 65536->0x462030c, 1->0x43320021, -1564147712->0x53e5ffe6, 196613->0x30e90008, 14876672->0x2130012, 983080->0xdf28, 131072->0x30000, 2->0x20002, -1563820032->?, 196613->0x90005, 31850496->0x10e30000, 17760296->0x22e30044, 65536->0x20710044, 1->0x200f36, -1563426816->0x20f020a, 196613->0x20000, 14876672->0x0002, 983084->?, 131072->0x70005, 2->0x11f0000, -1563099136->0x20e9007c, 196613->0x10000e, 31850496->0x10f010a, 17760300->0x70000, 65536->0x30003, 1->?, -1562705920->0xfe0005, 196613->0x40e30000, 14876672->0x51e30028, 983140->0x30700028, 131072->0x1040327, 2->0x11b000a, -1562378240->0x1248, 196613->0x50038, 31850496->0xb20e9, 17760356->0x40e30016, 65536->0x52e3002c, 1->0x3070002c, -1561985024->0x2040327, 196613->0x38000a, 14876672->0x1b0008, 983136->0x14c1, 131072->0xb20e9, 2->0x40e30006, -1561657344->0x52e30024, 196613->0x20320024, 31850496->0x43e3000d, 17760352->0x3390020, 65536->0x380009, 1->0x2390004, -1561264128->0x20e90005, 196613->0x16000b, 14876672->0x4840e3, 983112->0x4851e3, 131072->0x38a3070, 2->0xa0104, -1560936448->0x80038, 196613->0x1d6f001b, 31850496->0x20e90000, 17760328->0x6000b, 65536->0x3440e3, 1->0xf391071, -1560543232->0xa0000, 196613->0xa0038, 14876672->0x3450e3, 983104->0xf391071, 131072->0xa0000, 2->0x80039, -1560215552->0x1f94001b, 196613->0x20e90000, 31850496->0x6000b, 17760320->0x4040e3, 65536->0xf391071, 1->0xa0000, -1559822336->0xa0038, 196613->0x4050e3, 14876672->0xf391071, 983108->0xa0000, 131072->0x80039, 2->0x1ce4001b, -1559494656->0x20e90000, 196613->0x6000b, 31850496->0x4c40e3, 17760324->0x4c51e3, 196608->0x3273070, 131074->0xa0104, -1559101440->0x80038, 589829->0x1d70001b, 35782656->0x20e90000, 1770059->0x6000b, 80->0x5040e3, 255664240->0x5051e3, 36110338->0x3273070, 393216->0xa0104, 65538->0x80038, -1558708224->0x1d71001b, 14483461->0x20e90000, 1088618496->0x6000b, 275841072->0x3840e3, 3897->0x3851e3, 3735562->0x3273070, 1769480->0xa0104, 4680->0x80038, 729321->0x1f8d001b, 1088618501->0x20e90000, 275841076->0x6000b, 4209->0x3c40e3, 3735562->0x3c51e3, 1769480->0x3273070, 5313->0xa0104, 729321->0x80038, 1088618501->0x1f8e001b, 275841084->0x20e90000, 4209->0x6000b, 3735562->0x5440e3, 1769480->0x5451e3, 7535->0x3273070, 729321->0xa0104, 1088618501->0x80038, 275841024->0x1d8d001b, 3897->0x20e90000, 3735562->0x6000b, 1769480->0x5840e3, 7536->0x5851e3, 729321->0x3273070, 1088618501->0xa0104, 275841092->0x80038, 4209->0x1d8e001b, 3735562->0x20e90000, 1769480->0x6000b, 7537->0x5c40e3, 729321->0x5c51e3, 1088618501->0x3273070, 275841108->0xa0104, 4209->0x80038, 3735562->0x1f9b001b, 1769480->0x20e90000, 8091->0x6000b, 729321->0x6040e3, 1088618501->0x6051e3, 275841112->0x3273070, 4209->0xa0104, 3735562->0x80038, 1769480->0x1f9c001b, 8092->0x20e90000, 729321->0x6000b, 1088618501->0x6440e3, 275841116->0x6455e3, 4209->0x3273070, 3735562->0x50a0504, 1769480->0x80538, 8093->0x1f9d051b, 729321->0x20e90000, 1088618501->0x56000b, 275841104->0x70073, 4209->0x30004, 3735562->?, 1769480->0x470005, 8084->0x6120000, 729321->0x6050047, 1088618501->0x4431e3, 275841096->0x4442e3, 4209->0x3273070, 3735562->0x10a0213, 1769480->0x4e10b6, 7565->0x16120605, 729321->0x6050047, 1088618501->0x6c31e3, 275841100->0x6c42e3, 4209->0x3273070, 3735562->0x10a0213, 1769480->0x4e10b6, 7566->0x26120605, 729321->0x6050047, 1088618501->0x7031e3, 275841080->0x7042e3, 4209->0x3273070, 3735562->0x10a0213, 1769480->0x4e10b6, 7396->0x36120605, 729321->0x6050047, 1088749573->0x6831e3, 283705352->0x6842e3, 21->0x3273070, 3997706->0x10a0213, 1088749614->0x4e10b6, 283705352->0x46120605, 17->0x6050047, 275906572->0x3031e3, 4087->0x3044e3, 275906572->0x3273070, 4057->0x40a0413, 20447498->0x44e04b6, 275906590->0x0605, 4058->0x90000, 18809100->0x0003, 35783257->?, 275776090->0x7f0005, 135042->0x130000, 65995547->0x230012, 552140800->0x61e30284, 3276878->0x2120044, 5120233->0x200014b, 283705362->0x6c61e3, 131079->0x14b1312, 552141068->0x61e30300, 1376267->0x23120070, 57128->0x300014b, 131072->0x6861e3, 1->0x14b3312, -1556545536->0x61e30300, 196613->0x43120030, 283312128->0x300014b, 983080->0x2861e3, 262144->0x14b5312, 131075->0x61e30300, -1556283392->0x6312002c, 655365->0x300014b, 6422528->0x4861e3, 820578862->0x14b7312, 3276907->0x61e30300, 544277004->0x313004c, 2163427->0x14b0008, 393216->0x61e30300, 65538->0x3130050, -1555824640->0x14b0009, 19988485->0x61e30300, 1088618496->0x3130054, -250478552->0x14b000a, 200755->0x61e30300, 1088618496->0x3130058, 275841072->0x14b000b, 3897->0x61e30300, 3735562->0x3130038, 1088618510->0x14b000c, 275841064->0x61e30300, 3915->0x313003c, 18546700->0x14b000d, 4680->0x61e30300, 1192169->0x313005c, 1088618517->0x14b000e, 275841076->0x61e30300, 4209->0x3130060, 3735562->0x14b000f, 1088618510->0x61e30300, 275841064->0x3130064, 3915->0x14b0010, 18546700->0x61e30300, 5313->0x3130034, 1192169->0x14b0011, 1088618517->0x1120300, 275841084->0x32358321, 4209->0x3440014, 3735562->0x4210208, 1088618510->0xc4335, 275841064->0x10103d8, 3915->0x2080444, 18546700->0x4000444, 7535->0x44c4489, 1192169->0x31010107, 1088618517->0x10202d8, 275841024->0xec28, 3897->0x90000, 3735562->0x0004, 1088618510->?, 275841064->0x2f0005, 3915->0x50e50000, 18546700->0x20e90008, 7536->0x60000f, 1192169->0x61f060c, 1088618517->0x10e9002d, 275841092->0x6000f, 4209->0x1112000a, 3735562->0xa1033, 1088618510->0xd10e9, 275841064->0x60a0006, 3915->0x24c6289, 18546700->0x10f0807, 7537->0xf10e9, 1192169->0xa0006, 1088618517->0x2880123, 275841108->0xe20e9, 4209->0x6120016, 3735562->0xd0635, 1088618510->0x10802d8, 275841064->0x6010344, 3915->0x34c3389, 18546700->0x6d80807, 8091->0x28010106, 1192169->0xff428, 1088618517->0x30000, 275841112->0x0002, 4209->?, 3735562->0xd0005, 1088618510->0x10e50000, 275841064->0x20e90008, 3915->0x20000f, 18546700->0x21f020a, 8092->0x10e9002d, 1192169->0x2000f, 1088618517->0x20f020a, 275841116->0x30000, 4209->0x0002, 3735562->?, 1088618510->0x70005, 275841064->0x10e50000, 3915->0x20e90008, 18546700->0x20000c, 8093->0x20f0208, 1192169->0x50000, 1088618517->0x0005, 275841104->?, 4209->0x90005, 3735562->0x1e60000, 1088618510->0x2e6006c, 275841064->0x3e60070, 3915->0x4e60068, 18546700->0x0030, 8084->0x70000, 1192169->0x0004, 1088618517->?, 275841096->0x1f0005, 4209->0x10e90000, 3735562->0x4003f, 1088618510->0x82000a, 275841064->0x4010e9, 3915->0x10a0004, 18546700->0x10e91182, 7565->0x4003e, 1192169->0x2282020a, 1088618517->0x2010e9, 275841096->0x40a0004, 4209->0x54e94482, 3735562->0x30016, 1088618510->0x3f20e9, 275841064->0x40c0065, 3915->0xc20e9, 18546700->0x0000, 7566->0x60000, 1192169->0x0002, 1088618517->?, 275841080->0x190005, 4209->0x10e90000, 3735562->0x50135, 1088618510->0x10e9000a, 275841064->0x50136, 3915->0x10e9010a, 18546700->0x5012c, 7396->0x2282020a, 1192169->0xc310e9, 1088749589->0x30a0005, 283705352->0x53e93382, 21->0x21040016, 3997706->0xd20e9, 1088749620->0x730054, 283705352->0x30000, 17->0x10002, 275906572->?, 4087->0x510005, 275906572->0x10700000, 4057->0x10f67, 20447498->0x10e6f012, 275906596->0x220064, 4058->0x1070008b, 18809100->0x041f, 35783257->0x4810e8, 275776090->0x8b0022, 135042->0x41f1070, 65995547->0x10e80000, 552140800->0x220024, 3276878->0x1070007c, 5120233->0x0323, 283705362->0x4c10e8, 131079->0x7c0022, 1122173196->0x3231070, 275841064->0x10e80000, 134987->0x150028, 820576780->0x10e67fc0, 34930706->0x120070, 55592->0x7410e6, 196608->0x3f800015, 65536->0x7810e6, -1553530880->0x10e64012, 6029317->0x10e30060, 2228224->0x230060, 275775786->0x10e80284, 2368->0x220054, 213844073->0x10700269, 213844066->0x0fa0, 172228960->0x4010e8, 524819->0x231012, 733417->0x10e80284, 6423056->0x220058, 23071935->0x10700269, 1108478536->0x0fa0, 733417->0x3810e8, 6423056->0xbeb0060, 23071935->0x6c10e6, 303172169->0x2820e9, 733417->0x0021, 6423056->0xd0000, 23071935->0x10003, 571607626->?, 733417->0x770005, 6423056->0x120000, 23071935->0x3f800115, 1913784901->0xc380212, 733417->0x14b0005, 6423056->0x2128020c, 23071935->0x78a3e3, 1645349451->0x5193389, 733417->0x72f3ff0, 6423056->0x7380503, 23071935->?, 1376913997->0x32e0074, 733417->0x33b030b, 6423056->0xb120003, 23071935->0x74a3e3, 34802247->0x30b042d, 820576265->0xc043d, 34603019->0x430b789, 213844066->0x43b0507, 172360032->0x3bc70007, 655891->0x78a3e3, 733417->0x30b0ba8, 6423056->0x48a3e5, 23071935->0xc33e5, 34802252->0x7fc00415, 820576267->0x40a5e5, 34603019->0x1110e9, 65536->0x50c0005, 65537->0xfd91072, -1552547840->0x60a0005, 262149->0x1e0638, 275775488->0xfda1072, 3943->0x60c0005, 458752->0x8b061f, 131075->0xc67e5, -1552220160->?, 16515077->0x3468e3, 283705344->0xb08092e, 327705->0x5093b, 1181194->?, 14442549->0x1071e828, 1581289->0x40f39, 17432581->0x738070a, 213844578->0x64e3ffe3, 1057001->?, 34209810->0x1f0338, 13697579->0xf391071, 2686976->0x50a0004, 275841182->0x30538, 262937->0x41010228, 820576778->0x1c70bc7, 34930721->?, 544277002->0xb30e9, 2360090->0x60b0000, 9502761->0xba86b8c, 51843185->0xbc6010b, 34209796->0x90c38, 864489->0xc30e9, 17433109->0xb0000, 51912817->0x4b008c, 2686996->0xb0f020c, 275841199->0x160000, 262933->0x40001, 820576778->?, 34930721->0xa40005, 544276746->0x80000, 1311510->0x21120015, 10616873->0x2841123, 1065699->0x630213, 1781993->0x3152282, 17433109->0x2a93f80, 1065446->0x4160203, 1065443->0x48040000, 34935170->0x4128a04, 566640384->0xc130512, 1120403989->?, 544285129->0x4c82008f, 1311503->0x20c0ca8, 9175081->0xfe5cd89, 224526947->?, 1507896->0x1015000c, 1327843->0x3e57fc0, 2175209->0x10e90040, 34210325->0x30011, 1327846->0x1113030c, 1327843->0x10720000, 842265362->0x30fd9, 552140923->0x1238120a, 1376291->0x10720027, 1105723660->0x30fda, 2686988->0x608120c, 552140915->0x61f0012, 1376300->0x67e5008b, 585302540->0x1302000c, 856817696->0x7380002, 602675->0x62e30016, 2302185->0x142e0034, 17563669->0x143b0c02, 803304->0x11020006, 1122198056->0x7f070002, 820576276->0x1770b28, 34930721->0x100f39, 1105592586->0x238020a, 1495793684->0x62e30006, 51581041->0x10020034, 34209796->0x2020002, 2175209->?, 17433109->0x21302, 51650673->0x1b0f38, 1294467092->0xf390177, 5784291->0x20a0010, 1454313->0x40238, 17433109->0x3f801015, 5784038->0x110c0ca7, 552158248->0x111010a7, 1376291->0x100c0ca9, 544276748->0x30e9c289, 1311506->0x32f000b, 552156200->0x228c020b, 1376291->0x100202a8, 544276748->0x110202a6, 1311505->0x2e52d89, 552154152->0x3120044, 1376291->0x3020246, 544276748->0x2c06e5, 1311504->0xc40e9, 35793960->0x2e56ed2, 275776090->0x6e50048, 135042->0x7e50030, 532284187->0x53e9002c, 552140800->0x17620011, 3276878->0x43d120a, 277024881->0x55890011, 51118081->0x2010744, 5120233->?, 52101170->0x3010744, 46->?, 5120233->0xf554071, 56754226->0x70b98ba, 552144063->0x558c75cb, 1245200->0x3010644, 552141066->0x2446889, 1179721->0x2a890201, 463081->0x10404d8, 17563650->0x130202, 131465755->0x3f800315, 544276480->?, 1182004->0x5050f, 16777432->0x20002, -14286807->?, 16777216->0x310005, 65547->0x30e50000, 10027008->0x20710040, 9502720->0x400fc7, 196608->0x39000a, 8978432->0x1220022, 8388608->0x1070025a, 7602176->0x10f82, 4325376->0x4f021b, 2883584->0x20e90000, 2031616->0x21004e, 1179648->0x3042e3, 327680->0x4820e9, 196608->0x21b0021, 65537->0x0075, -1549860864->0x4e20e9, 4390917->0x10e90021, 275775488->0x10007, 131624->0x21b010c, 542765074->0x0bcd, 1182917->0x9342071, 214179931->0x31e50012, 199950688->0x7b0040, 215294297->?, 214835291->0x1d30e9, 214900827->0x0401, 215228761->0x60000, 215097689->0x0002, 215162971->?, -858980332->0x220005, 542719436->0x40e50000, 269618390->0x10e9005c, 214376540->0x0135, 214573148->0x87000a, 214704220->0x41e50082, 2143289365->0x10e9005c, 214769753->0x10136, 542900242->0x1187010a, 2231504->0x42e51182, 275775519->0x10e9005c, 64->0x2012c, 214114395->0x2282020a, 2031650->0x5c43e5, 4198512->0xc310e9, 542834688->0x30a0003, 1343360209->0x53e93382, 200482905->0x21050019, 40960034->0x30073, 265293936->0x0002, 542834688->?, 3055->0x60005, 131072->0x10e50000, 2->0x20e90038, -1548419072->0x20000b, 196613->0x30072, 22609920->0x0002, 17763533->?, 131072->0x60005, 2->0x10e50000, -1548025856->0x20e90038, 196613->0x20000c, 22740992->0x140072, 17894606->0x30003, 131072->?, 2->0xd10005, -1547632640->0x80000, 196613->0x1020011, 22740992->0x2d80013, 17894607->0x2282ff01, 131072->0x3f800315, }
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.KeyPosition.calcPathPosition(float, float, float, float):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0003: UNKNOWN(0x31E3), method: android.support.constraint.motion.KeyPosition.calcScreenPosition(int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0003: UNKNOWN(0x31E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0009: UNKNOWN(0x34E6), method: android.support.constraint.motion.KeyPosition.calcScreenPosition(int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0009: UNKNOWN(0x34E6)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0010: UNKNOWN(0x34E6), method: android.support.constraint.motion.KeyPosition.calcScreenPosition(int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0010: UNKNOWN(0x34E6)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    private void calcScreenPosition(int r4, int r5) {
        /*
            r3 = this;
            r0 = 0
            int r4 = r4 - r0
            float r4 = (float) r4
            // decode failed: Unknown instruction: '0x0003: UNKNOWN(0x31E3)'
            r0 = r168[r4]
            r1 = r0
            float r2 = (float) r0
            float r4 = r4 + r2
            // decode failed: Unknown instruction: '0x0009: UNKNOWN(0x34E6)'
            if (r0 == 0) goto L5bb
            float r4 = (float) r5
            float r4 = r4 * r1
            float r4 = r4 + r2
            // decode failed: Unknown instruction: '0x0010: UNKNOWN(0x34E6)'
            if (r0 > 0) goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.KeyPosition.calcScreenPosition(int, int):void");
    }

    @Override // android.support.constraint.motion.Key
    public void addValues(HashMap<String, SplineSet> hashMap) {
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x20E3), method: android.support.constraint.motion.KeyPosition.calcPosition(int, int, float, float, float, float):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x20E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.support.constraint.motion.KeyPositionBase
    void calcPosition(int r3, int r4, float r5, float r6, float r7, float r8) {
        /*
            r2 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x20E3)'
            switch(r0) {
            // error: 0x0001: SWITCH  (r0 I:??)no payload
            r0 = move-exception
            r1 = 2
            if (r0 == r1) goto Lc
            r2.calcCartesianPosition(r5, r6, r7, r8)
            r2.calcScreenPosition(r3, r4)
            r2.calcPathPosition(r5, r6, r7, r8)
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.KeyPosition.calcPosition(int, int, float, float, float, float):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: android.support.constraint.motion.KeyPosition.getPositionX():float
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.support.constraint.motion.KeyPositionBase
    float getPositionX() {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            if (r0 == 0) goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.KeyPosition.getPositionX():float");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E3), method: android.support.constraint.motion.KeyPosition.getPositionY():float
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.support.constraint.motion.KeyPositionBase
    float getPositionY() {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E3)'
            if (r0 > 0) goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.KeyPosition.getPositionY():float");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.intersects(int, int, android.graphics.RectF, android.graphics.RectF, float, float):boolean
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0004: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.intersects(int, int, android.graphics.RectF, android.graphics.RectF, float, float):boolean
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0004: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0008: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.intersects(int, int, android.graphics.RectF, android.graphics.RectF, float, float):boolean
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0008: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x000C: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.intersects(int, int, android.graphics.RectF, android.graphics.RectF, float, float):boolean
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000C: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0013: UNKNOWN(0x07EA), method: android.support.constraint.motion.KeyPosition.intersects(int, int, android.graphics.RectF, android.graphics.RectF, float, float):boolean
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0013: UNKNOWN(0x07EA)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0023: UNKNOWN(0x78E3), method: android.support.constraint.motion.KeyPosition.intersects(int, int, android.graphics.RectF, android.graphics.RectF, float, float):boolean
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0023: UNKNOWN(0x78E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.support.constraint.motion.KeyPositionBase
    public boolean intersects(int r8, int r9, android.graphics.RectF r10, android.graphics.RectF r11, float r12, float r13) {
        /*
            r7 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = move-result
            r3 = move-result
            // decode failed: Unknown instruction: '0x0004: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = move-result
            r4 = move-result
            // decode failed: Unknown instruction: '0x0008: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = move-result
            r5 = move-result
            // decode failed: Unknown instruction: '0x000C: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = move-result
            r6 = move-result
            r0 = r7
            r1 = r8
            r2 = r9
            // decode failed: Unknown instruction: '0x0013: UNKNOWN(0x07EA)'
            r0 = 2028142592(0x78e30000, float:3.6832856E34)
            if (r0 == 0) goto LB_7322
            java.lang.Math.abs(r12)
            r8 = move-result
            r9 = 1101004800(0x41a00000, float:20.0)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 >= 0) goto L30
            // decode failed: Unknown instruction: '0x0023: UNKNOWN(0x78E3)'
            if (r0 > 0) goto LB_7215
            java.lang.Math.abs(r13)
            r8 = move-result
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 >= 0) goto L30
            r8 = 1
            return r8
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.KeyPosition.intersects(int, int, android.graphics.RectF, android.graphics.RectF, float, float):boolean");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x30E9), method: android.support.constraint.motion.KeyPosition.load(android.content.Context, android.util.AttributeSet):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x30E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.support.constraint.motion.Key
    public void load(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            int[] r0 = android.support.constraint.R.styleable.KeyPosition
            // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x30E9)'
            android.support.constraint.ConstraintLayout.AnonymousClass1.$SwitchMap$android$support$constraint$solver$widgets$ConstraintWidget$DimensionBehaviour = r0
            r2 = move-result
            android.support.constraint.motion.KeyPosition.Loader.access$000(r1, r2)
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.KeyPosition.load(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x70E3), method: android.support.constraint.motion.KeyPosition.positionAttributes(android.view.View, android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x70E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x000F: UNKNOWN(0x07EA), method: android.support.constraint.motion.KeyPosition.positionAttributes(android.view.View, android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000F: UNKNOWN(0x07EA)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0013: UNKNOWN(0x08EA), method: android.support.constraint.motion.KeyPosition.positionAttributes(android.view.View, android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0013: UNKNOWN(0x08EA)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x001E: UNKNOWN(0x07EA), method: android.support.constraint.motion.KeyPosition.positionAttributes(android.view.View, android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x001E: UNKNOWN(0x07EA)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.support.constraint.motion.KeyPositionBase
    public void positionAttributes(android.view.View r8, android.graphics.RectF r9, android.graphics.RectF r10, float r11, float r12, java.lang.String[] r13, float[] r14) {
        /*
            r7 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x70E3)'
            switch(r0) {
            // error: 0x0001: SWITCH  (r0 I:??)no payload
            r0 = 271720722(0x10322112, float:3.5129787E-29)
            r0 = move-exception
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            // decode failed: Unknown instruction: '0x000F: UNKNOWN(0x07EA)'
            r0 = 0
            // decode failed: Unknown instruction: '0x0013: UNKNOWN(0x08EA)'
            java.lang.String r0 = "\u0004"
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            // decode failed: Unknown instruction: '0x001E: UNKNOWN(0x07EA)'
            java.lang.String r0 = ""
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.KeyPosition.positionAttributes(android.view.View, android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.positionCartAttributes(android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0004: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.positionCartAttributes(android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0004: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0008: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.positionCartAttributes(android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0008: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x000C: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.positionCartAttributes(android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000C: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x001D: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.positionCartAttributes(android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x001D: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    void positionCartAttributes(android.graphics.RectF r7, android.graphics.RectF r8, float r9, float r10, java.lang.String[] r11, float[] r12) {
        /*
            r6 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = r0
            r0 = move-result
            // decode failed: Unknown instruction: '0x0004: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = r0
            r7 = move-result
            // decode failed: Unknown instruction: '0x0008: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = r266
            // decode failed: Unknown instruction: '0x000C: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = r2058
            float r1 = r1 - r0
            float r8 = r8 - r7
            r2 = 0
            r3 = r11[r2]
            java.lang.String r4 = "percentX"
            r5 = 1
            if (r3 == 0) goto L35
            r11 = r11[r2]
            // decode failed: Unknown instruction: '0x001D: UNKNOWN(0x20E9)'
            r0 = r0
            int r0 = r0 % r0
            r11 = move-result
            if (r11 == 0) goto L2c
            float r9 = r9 - r0
            float r9 = r9 / r1
            r12[r2] = r9
            float r10 = r10 - r7
            float r10 = r10 / r8
            r12[r5] = r10
            goto L44
            float r9 = r9 - r0
            float r9 = r9 / r1
            r12[r5] = r9
            float r10 = r10 - r7
            float r10 = r10 / r8
            r12[r2] = r10
            goto L44
            r11[r2] = r4
            float r9 = r9 - r0
            float r9 = r9 / r1
            r12[r2] = r9
            java.lang.String r9 = "percentY"
            r11[r5] = r9
            float r10 = r10 - r7
            float r10 = r10 / r8
            r12[r5] = r10
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.KeyPosition.positionCartAttributes(android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.positionPathAttributes(android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0004: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.positionPathAttributes(android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0004: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0008: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.positionPathAttributes(android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0008: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x000C: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.positionPathAttributes(android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000C: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x002A: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.positionPathAttributes(android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002A: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x004E: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.positionPathAttributes(android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x004E: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    void positionPathAttributes(android.graphics.RectF r13, android.graphics.RectF r14, float r15, float r16, java.lang.String[] r17, float[] r18) {
        /*
            r12 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = move-exception
            r0 = move-result
            // decode failed: Unknown instruction: '0x0004: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = move-exception
            r1 = move-result
            // decode failed: Unknown instruction: '0x0008: UNKNOWN(0x10E9)'
            r0 = move-result
            return
            r2 = move-result
            // decode failed: Unknown instruction: '0x000C: UNKNOWN(0x10E9)'
            r0 = move-result
            return
            r3 = move-result
            float r2 = r2 - r0
            float r3 = r3 - r1
            double r4 = (double) r2
            double r6 = (double) r3
            java.lang.Math.hypot(r4, r6)
            r4 = move-result
            float r4 = (float) r4
            double r5 = (double) r4
            r7 = 1
            r8 = 0
            r9 = 4547007122018943789(0x3f1a36e2eb1c432d, double:1.0E-4)
            int r11 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r11 >= 0) goto L33
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "distance ~ 0"
            // decode failed: Unknown instruction: '0x002A: UNKNOWN(0x20E9)'
            switch(r0) {
            // error: 0x002b: SWITCH  (r0 I:??)no payload
            r18[r8] = r0
            r18[r7] = r0
            float r2 = r2 / r4
            float r3 = r3 / r4
            float r1 = r16 - r1
            float r5 = r2 * r1
            float r0 = r15 - r0
            float r6 = r0 * r3
            float r5 = r5 - r6
            float r5 = r5 / r4
            float r2 = r2 * r0
            float r3 = r3 * r1
            float r2 = r2 + r3
            float r2 = r2 / r4
            r0 = r17[r8]
            java.lang.String r1 = "percentX"
            if (r0 == 0) goto L59
            r0 = r17[r8]
            // decode failed: Unknown instruction: '0x004E: UNKNOWN(0x20E9)'
            r0 = r0
            r0 = r0
            r0 = move-result
            if (r0 == 0) goto L64
            r18[r8] = r2
            r18[r7] = r5
            goto L64
            r17[r8] = r1
            java.lang.String r0 = "percentY"
            r17[r7] = r0
            r18[r8] = r2
            r18[r7] = r5
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.KeyPosition.positionPathAttributes(android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.positionScreenAttributes(android.view.View, android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0012: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.positionScreenAttributes(android.view.View, android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0012: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0016: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.positionScreenAttributes(android.view.View, android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0016: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0025: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.positionScreenAttributes(android.view.View, android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0025: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    void positionScreenAttributes(android.view.View r4, android.graphics.RectF r5, android.graphics.RectF r6, float r7, float r8, java.lang.String[] r9, float[] r10) {
        /*
            r3 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            r0 = move-result
            r0 = r4329
            r0 = move-result
            r0 = r4329
            r0 = move-result
            r4329 = r12
            r4329 = r246
            r0 = r0
            r4 = move-result
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            // decode failed: Unknown instruction: '0x0012: UNKNOWN(0x10E9)'
            switch(r1) {
            // error: 0x0013: SWITCH  (r1 I:??)no payload
            // decode failed: Unknown instruction: '0x0016: UNKNOWN(0x10E9)'
            long r0 = r0 << r0
            r0 = r0
            r4 = move-result
            r6 = 0
            r0 = r9[r6]
            java.lang.String r1 = "percentX"
            r2 = 1
            if (r0 == 0) goto L3d
            r9 = r9[r6]
            // decode failed: Unknown instruction: '0x0025: UNKNOWN(0x20E9)'
            r0 = r0
            int r0 = r10 - r9
            if (r9 == 0) goto L34
            float r5 = (float) r5
            float r7 = r7 / r5
            r10[r6] = r7
            float r4 = (float) r4
            float r8 = r8 / r4
            r10[r2] = r8
            goto L4c
            float r5 = (float) r5
            float r7 = r7 / r5
            r10[r2] = r7
            float r4 = (float) r4
            float r8 = r8 / r4
            r10[r6] = r8
            goto L4c
            r9[r6] = r1
            float r5 = (float) r5
            float r7 = r7 / r5
            r10[r6] = r7
            java.lang.String r5 = "percentY"
            r9[r2] = r5
            float r4 = (float) r4
            float r8 = r8 / r4
            r10[r2] = r8
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.KeyPosition.positionScreenAttributes(android.view.View, android.graphics.RectF, android.graphics.RectF, float, float, java.lang.String[], float[]):void");
    }

    /*  JADX ERROR: Dependency scan failed at insn: 0x0084: FILLED_NEW_ARRAY 
        java.lang.IllegalArgumentException
        	at java.nio.Buffer.position(Buffer.java:244)
        	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
        	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
        	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
        	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInsn(UsageInfoVisitor.java:98)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.lambda$processInstructions$0(UsageInfoVisitor.java:84)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processInstructions(UsageInfoVisitor.java:82)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processMethod(UsageInfoVisitor.java:67)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.processClass(UsageInfoVisitor.java:56)
        	at jadx.core.dex.visitors.usage.UsageInfoVisitor.init(UsageInfoVisitor.java:41)
        	at jadx.core.dex.nodes.RootNode.runPreDecompileStage(RootNode.java:270)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E9), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x000B: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000B: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0016: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0016: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0021: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0021: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x002C: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x002C: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0037: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0037: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0042: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0042: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x004D: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x004D: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x005A: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x005A: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x005E: UNKNOWN(0x12E6), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x005E: UNKNOWN(0x12E6)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0061: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0061: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0065: UNKNOWN(0x12E6), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0065: UNKNOWN(0x12E6)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0068: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0068: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x006C: UNKNOWN(0x12E6), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x006C: UNKNOWN(0x12E6)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x006F: UNKNOWN(0x0040), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x006F: UNKNOWN(0x0040)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0071: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0071: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0075: UNKNOWN(0x12E6), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0075: UNKNOWN(0x12E6)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0076: UNKNOWN(0x0040), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0076: UNKNOWN(0x0040)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0078: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0078: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x007C: UNKNOWN(0x12E6), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x007C: UNKNOWN(0x12E6)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x007F: UNKNOWN(0x20E9), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x007F: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0083: UNKNOWN(0x12E6), method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0083: UNKNOWN(0x12E6)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0084: FILLED_NEW_ARRAY , method: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void
        java.lang.IllegalArgumentException
        	at java.nio.Buffer.position(Buffer.java:244)
        	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
        	at jadx.plugins.input.dex.sections.SectionReader.getString(SectionReader.java:175)
        	at jadx.plugins.input.dex.sections.SectionReader.getType(SectionReader.java:165)
        	at jadx.plugins.input.dex.insns.DexInsnData.getIndexAsType(DexInsnData.java:126)
        	at jadx.core.dex.instructions.InsnDecoder.filledNewArray(InsnDecoder.java:540)
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:470)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:106)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.support.constraint.motion.Key
    public void setValue(java.lang.String r2, java.lang.Object r3) {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E9)'
            r0 = r0
            r0 = r10
            switch(r0) {
            // error: 0x0004: SWITCH  (r0 I:??)no payload
            goto L55
            java.lang.String r0 = "percentY"
            // decode failed: Unknown instruction: '0x000B: UNKNOWN(0x20E9)'
            r0 = r0
            r0 = r522
            if (r2 == 0) goto L55
            r2 = 6
            goto L56
            java.lang.String r0 = "percentX"
            // decode failed: Unknown instruction: '0x0016: UNKNOWN(0x20E9)'
            r0 = r0
            r0 = r522
            if (r2 == 0) goto L55
            r2 = 5
            goto L56
            java.lang.String r0 = "sizePercent"
            // decode failed: Unknown instruction: '0x0021: UNKNOWN(0x20E9)'
            r0 = r0
            r0 = r522
            if (r2 == 0) goto L55
            r2 = 4
            goto L56
            java.lang.String r0 = "drawPath"
            // decode failed: Unknown instruction: '0x002C: UNKNOWN(0x20E9)'
            r0 = r0
            r0 = r522
            if (r2 == 0) goto L55
            r2 = 1
            goto L56
            java.lang.String r0 = "percentHeight"
            // decode failed: Unknown instruction: '0x0037: UNKNOWN(0x20E9)'
            r0 = r0
            r0 = r522
            if (r2 == 0) goto L55
            r2 = 3
            goto L56
            java.lang.String r0 = "percentWidth"
            // decode failed: Unknown instruction: '0x0042: UNKNOWN(0x20E9)'
            r0 = r0
            r0 = r522
            if (r2 == 0) goto L55
            r2 = 2
            goto L56
            java.lang.String r0 = "transitionEasing"
            // decode failed: Unknown instruction: '0x004D: UNKNOWN(0x20E9)'
            r0 = r0
            r0 = r522
            if (r2 == 0) goto L55
            r2 = 0
            goto L56
            r2 = -1
            switch(r2) {
            // error: 0x0056: SWITCH  (r2 I:??)no payload
            goto L8c
            // decode failed: Unknown instruction: '0x005A: UNKNOWN(0x20E9)'
            r0 = 0
            int r0 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            // decode failed: Unknown instruction: '0x005E: UNKNOWN(0x12E6)'
            r40[r44] = r0
            // decode failed: Unknown instruction: '0x0061: UNKNOWN(0x20E9)'
            r0 = 0
            int r0 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            // decode failed: Unknown instruction: '0x0065: UNKNOWN(0x12E6)'
            r0 = r40[r37]
            // decode failed: Unknown instruction: '0x0068: UNKNOWN(0x20E9)'
            r0 = 0
            int r0 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            // decode failed: Unknown instruction: '0x006C: UNKNOWN(0x12E6)'
            r0 = r230[r18]
            // decode failed: Unknown instruction: '0x006F: UNKNOWN(0x0040)'
            goto L8c
            // decode failed: Unknown instruction: '0x0071: UNKNOWN(0x20E9)'
            r0 = 0
            int r0 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            // decode failed: Unknown instruction: '0x0075: UNKNOWN(0x12E6)'
            // decode failed: Unknown instruction: '0x0076: UNKNOWN(0x0040)'
            goto L8c
            // decode failed: Unknown instruction: '0x0078: UNKNOWN(0x20E9)'
            r0 = 0
            int r0 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            // decode failed: Unknown instruction: '0x007C: UNKNOWN(0x12E6)'
            r0 = r40[r14]
            // decode failed: Unknown instruction: '0x007F: UNKNOWN(0x20E9)'
            r0 = 49
            r2 = move-result
            // decode failed: Unknown instruction: '0x0083: UNKNOWN(0x12E6)'
            // decode failed: null
            r0 = r0
            r524 = r4840
            boolean r0 = r0 instanceof android.support.constraint.motion.KeyCycleOscillator.WavePoint
            switch-data {-1812823328->0x0046, -1127236479->0x003b, -1017587252->0x0030, -827014263->0x0025, -200259324->0x001a, 428090547->0x000f, 428090548->0x0004, }
            switch-data {0->0x0030, 1->0x0029, 2->0x0022, 3->0x001b, 4->0x0012, 5->0x000b, 6->0x0004, }
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.motion.KeyPosition.setValue(java.lang.String, java.lang.Object):void");
    }

    /* loaded from: classes5.dex */
    private static class Loader {
        private static final int CURVE_FIT = 4;
        private static final int DRAW_PATH = 5;
        private static final int FRAME_POSITION = 2;
        private static final int PATH_MOTION_ARC = 10;
        private static final int PERCENT_HEIGHT = 12;
        private static final int PERCENT_WIDTH = 11;
        private static final int PERCENT_X = 6;
        private static final int PERCENT_Y = 7;
        private static final int SIZE_PERCENT = 8;
        private static final int TARGET_ID = 1;
        private static final int TRANSITION_EASING = 3;
        private static final int TYPE = 9;
        private static SparseIntArray mAttrMap;

        private Loader() {
        }

        static /* synthetic */ void access$000(KeyPosition keyPosition, TypedArray typedArray) {
            read(keyPosition, typedArray);
        }
    }
}
