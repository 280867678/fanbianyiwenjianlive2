package tencent.p777y9;

/* renamed from: tencent.y9.a */
/* loaded from: classes.dex */
public class MiddleOutFallbackStrategy implements StackTraceTrimmingStrategy {

    /* renamed from: a */
    public final StackTraceTrimmingStrategy[] f26426a;

    /* renamed from: b */
    public final MiddleOutStrategy f26427b;

    public MiddleOutFallbackStrategy(int i, StackTraceTrimmingStrategy... dVarArr) {
        this.f26426a = dVarArr;
        this.f26427b = new MiddleOutStrategy(i);
    }

    @Override // tencent.p777y9.StackTraceTrimmingStrategy
    /* renamed from: a */
    public StackTraceElement[] mo554a(StackTraceElement[] stackTraceElementArr) {
        StackTraceTrimmingStrategy[] dVarArr;
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (StackTraceTrimmingStrategy dVar : this.f26426a) {
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = dVar.mo554a(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? this.f26427b.mo554a(stackTraceElementArr2) : stackTraceElementArr2;
    }
}
