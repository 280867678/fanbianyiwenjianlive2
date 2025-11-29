package tencent.p777y9;

/* renamed from: tencent.y9.b */
/* loaded from: classes.dex */
public class MiddleOutStrategy implements StackTraceTrimmingStrategy {

    /* renamed from: a */
    public final int f26428a;

    public MiddleOutStrategy(int i) {
        this.f26428a = i;
    }

    @Override // tencent.p777y9.StackTraceTrimmingStrategy
    /* renamed from: a */
    public StackTraceElement[] mo554a(StackTraceElement[] stackTraceElementArr) {
        int length = stackTraceElementArr.length;
        int i = this.f26428a;
        if (length <= i) {
            return stackTraceElementArr;
        }
        int i2 = i / 2;
        int i3 = i - i2;
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[i];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, i3);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - i2, stackTraceElementArr2, i3, i2);
        return stackTraceElementArr2;
    }
}
