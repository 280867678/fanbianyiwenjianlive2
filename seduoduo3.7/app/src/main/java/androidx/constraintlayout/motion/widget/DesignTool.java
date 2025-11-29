package androidx.constraintlayout.motion.widget;

import android.util.Pair;
import java.util.HashMap;

/* loaded from: classes.dex */
public class DesignTool implements ProxyInterface {

    /* renamed from: a */
    public static final HashMap<Pair<Integer, Integer>, String> f1658a = new HashMap<>();

    /* renamed from: b */
    public static final HashMap<String, String> f1659b = new HashMap<>();

    /* renamed from: c */
    public final MotionLayout f1660c;

    /* renamed from: d */
    public String f1661d = null;

    /* renamed from: e */
    public String f1662e = null;

    /* renamed from: f */
    public int f1663f = -1;

    /* renamed from: g */
    public int f1664g = -1;

    static {
        f1658a.put(Pair.create(4, 4), "layout_constraintBottom_toBottomOf");
        f1658a.put(Pair.create(4, 3), "layout_constraintBottom_toTopOf");
        f1658a.put(Pair.create(3, 4), "layout_constraintTop_toBottomOf");
        f1658a.put(Pair.create(3, 3), "layout_constraintTop_toTopOf");
        f1658a.put(Pair.create(6, 6), "layout_constraintStart_toStartOf");
        f1658a.put(Pair.create(6, 7), "layout_constraintStart_toEndOf");
        f1658a.put(Pair.create(7, 6), "layout_constraintEnd_toStartOf");
        f1658a.put(Pair.create(7, 7), "layout_constraintEnd_toEndOf");
        f1658a.put(Pair.create(1, 1), "layout_constraintLeft_toLeftOf");
        f1658a.put(Pair.create(1, 2), "layout_constraintLeft_toRightOf");
        f1658a.put(Pair.create(2, 2), "layout_constraintRight_toRightOf");
        f1658a.put(Pair.create(2, 1), "layout_constraintRight_toLeftOf");
        f1658a.put(Pair.create(5, 5), "layout_constraintBaseline_toBaselineOf");
        f1659b.put("layout_constraintBottom_toBottomOf", "layout_marginBottom");
        f1659b.put("layout_constraintBottom_toTopOf", "layout_marginBottom");
        f1659b.put("layout_constraintTop_toBottomOf", "layout_marginTop");
        f1659b.put("layout_constraintTop_toTopOf", "layout_marginTop");
        f1659b.put("layout_constraintStart_toStartOf", "layout_marginStart");
        f1659b.put("layout_constraintStart_toEndOf", "layout_marginStart");
        f1659b.put("layout_constraintEnd_toStartOf", "layout_marginEnd");
        f1659b.put("layout_constraintEnd_toEndOf", "layout_marginEnd");
        f1659b.put("layout_constraintLeft_toLeftOf", "layout_marginLeft");
        f1659b.put("layout_constraintLeft_toRightOf", "layout_marginLeft");
        f1659b.put("layout_constraintRight_toRightOf", "layout_marginRight");
        f1659b.put("layout_constraintRight_toLeftOf", "layout_marginRight");
    }

    public DesignTool(MotionLayout motionLayout) {
        this.f1660c = motionLayout;
    }
}
