package tencent.p092c9;

/* renamed from: tencent.c9.o */
/* loaded from: classes.dex */
public class EmptyImmutableListMultimap extends ImmutableListMultimap<Object, Object> {

    /* renamed from: f */
    public static final EmptyImmutableListMultimap f6737f = new EmptyImmutableListMultimap();
    private static final long serialVersionUID = 0;

    public EmptyImmutableListMultimap() {
        super(RegularImmutableMap.f6714g, 0);
    }

    private Object readResolve() {
        return f6737f;
    }
}
