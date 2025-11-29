package rxc.functions;

import rxc.internal.operators.CryptoBox;

/* loaded from: classes6.dex */
public final class Functions {
    private Functions() {
        throw new IllegalStateException(CryptoBox.decrypt("A3A73290A15D41E4D1A7D354B36D34CA"));
    }

    public static <R> FuncN<R> fromFunc(final Func0<? extends R> func0) {
        return new FuncN<R>() { // from class: rxc.functions.Functions.1
            /* JADX WARN: Type inference failed for: r2v4, types: [R, java.lang.Object] */
            @Override // rxc.functions.FuncN
            public R call(Object... objArr) {
                if (objArr.length == 0) {
                    return Func0.this.call();
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("713218FA58F4FD9417B8516B7D9938FECB347056D830B1530512AF8C799CB10A"));
            }
        };
    }

    public static <T0, R> FuncN<R> fromFunc(final Func1<? super T0, ? extends R> func1) {
        return new FuncN<R>() { // from class: rxc.functions.Functions.2
            /* JADX WARN: Type inference failed for: r3v3, types: [R, java.lang.Object] */
            @Override // rxc.functions.FuncN
            public R call(Object... objArr) {
                if (objArr.length == 1) {
                    return Func1.this.call(objArr[0]);
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("D430DDDFD61FF889509C430CA8555B03A315006F954330901E70B8DE84E2F997"));
            }
        };
    }

    public static <T0, T1, R> FuncN<R> fromFunc(final Func2<? super T0, ? super T1, ? extends R> func2) {
        return new FuncN<R>() { // from class: rxc.functions.Functions.3
            /* JADX WARN: Type inference failed for: r4v3, types: [R, java.lang.Object] */
            @Override // rxc.functions.FuncN
            public R call(Object... objArr) {
                if (objArr.length == 2) {
                    return Func2.this.call(objArr[0], objArr[1]);
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("33C25844E51D0425695BD498628B66017ED2BE2690BD8B7F18B9EDEEC55D84D2"));
            }
        };
    }

    public static <T0, T1, T2, R> FuncN<R> fromFunc(final Func3<? super T0, ? super T1, ? super T2, ? extends R> func3) {
        return new FuncN<R>() { // from class: rxc.functions.Functions.4
            /* JADX WARN: Type inference failed for: r5v3, types: [R, java.lang.Object] */
            @Override // rxc.functions.FuncN
            public R call(Object... objArr) {
                if (objArr.length == 3) {
                    return Func3.this.call(objArr[0], objArr[1], objArr[2]);
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("66BFD8264A831B7331A231B7363E8499A98A0A713C992CCC92C4C9311FA0F1A0"));
            }
        };
    }

    public static <T0, T1, T2, T3, R> FuncN<R> fromFunc(final Func4<? super T0, ? super T1, ? super T2, ? super T3, ? extends R> func4) {
        return new FuncN<R>() { // from class: rxc.functions.Functions.5
            /* JADX WARN: Type inference failed for: r6v3, types: [R, java.lang.Object] */
            @Override // rxc.functions.FuncN
            public R call(Object... objArr) {
                if (objArr.length == 4) {
                    return Func4.this.call(objArr[0], objArr[1], objArr[2], objArr[3]);
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("AE559681219A5286EDB2D98B58D0BF3AACCC3A9C90F2E60CA7EE0A1947D653B8"));
            }
        };
    }

    public static <T0, T1, T2, T3, T4, R> FuncN<R> fromFunc(final Func5<? super T0, ? super T1, ? super T2, ? super T3, ? super T4, ? extends R> func5) {
        return new FuncN<R>() { // from class: rxc.functions.Functions.6
            /* JADX WARN: Type inference failed for: r9v2, types: [R, java.lang.Object] */
            @Override // rxc.functions.FuncN
            public R call(Object... objArr) {
                if (objArr.length == 5) {
                    return Func5.this.call(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("849E1167BAB16401F0D03A2D396BF9CA5C4D826DBBC0BCAACD7246D57031CF10"));
            }
        };
    }

    public static <T0, T1, T2, T3, T4, T5, R> FuncN<R> fromFunc(final Func6<? super T0, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> func6) {
        return new FuncN<R>() { // from class: rxc.functions.Functions.7
            /* JADX WARN: Type inference failed for: r10v2, types: [R, java.lang.Object] */
            @Override // rxc.functions.FuncN
            public R call(Object... objArr) {
                if (objArr.length == 6) {
                    return Func6.this.call(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("A6A3883D3808E7D75A2BF9AEB17533BB7311660ED1F15E339DA61F44A9455D47"));
            }
        };
    }

    public static <T0, T1, T2, T3, T4, T5, T6, R> FuncN<R> fromFunc(final Func7<? super T0, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> func7) {
        return new FuncN<R>() { // from class: rxc.functions.Functions.8
            /* JADX WARN: Type inference failed for: r11v2, types: [R, java.lang.Object] */
            @Override // rxc.functions.FuncN
            public R call(Object... objArr) {
                if (objArr.length == 7) {
                    return Func7.this.call(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6]);
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("61B8E6102B5C4FFBB47D1E8D900057C103451D9D5B523CC96D78303F43599FAF"));
            }
        };
    }

    public static <T0, T1, T2, T3, T4, T5, T6, T7, R> FuncN<R> fromFunc(final Func8<? super T0, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> func8) {
        return new FuncN<R>() { // from class: rxc.functions.Functions.9
            /* JADX WARN: Type inference failed for: r12v2, types: [R, java.lang.Object] */
            @Override // rxc.functions.FuncN
            public R call(Object... objArr) {
                if (objArr.length == 8) {
                    return Func8.this.call(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7]);
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("E564DDFC50E173D1311DD410DB56C228040696C905C4ED89031CD0D81D4F18E1"));
            }
        };
    }

    public static <T0, T1, T2, T3, T4, T5, T6, T7, T8, R> FuncN<R> fromFunc(final Func9<? super T0, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> func9) {
        return new FuncN<R>() { // from class: rxc.functions.Functions.10
            /* JADX WARN: Type inference failed for: r13v2, types: [R, java.lang.Object] */
            @Override // rxc.functions.FuncN
            public R call(Object... objArr) {
                if (objArr.length == 9) {
                    return Func9.this.call(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7], objArr[8]);
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("6BDA045D298A6FC8C34C27D09F30FCC0091705CED32ABB89A7FF162211EDA9DD"));
            }
        };
    }

    public static FuncN<Void> fromAction(final Action0 action0) {
        return new FuncN<Void>() { // from class: rxc.functions.Functions.11
            @Override // rxc.functions.FuncN
            public Void call(Object... objArr) {
                if (objArr.length == 0) {
                    Action0.this.call();
                    return null;
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("D299C73F5712A01261390A21AF760EB5829F480E67D27B8EAAF0559EAB674D60"));
            }
        };
    }

    public static <T0> FuncN<Void> fromAction(final Action1<? super T0> action1) {
        return new FuncN<Void>() { // from class: rxc.functions.Functions.12
            @Override // rxc.functions.FuncN
            public Void call(Object... objArr) {
                if (objArr.length == 1) {
                    Action1.this.call(objArr[0]);
                    return null;
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("2CBCC4CAA9515C2A647BF51121BEC2538CC0AECC216E9D21B331898CE2C6A1BE"));
            }
        };
    }

    public static <T0, T1> FuncN<Void> fromAction(final Action2<? super T0, ? super T1> action2) {
        return new FuncN<Void>() { // from class: rxc.functions.Functions.13
            @Override // rxc.functions.FuncN
            public Void call(Object... objArr) {
                if (objArr.length == 2) {
                    Action2.this.call(objArr[0], objArr[1]);
                    return null;
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("E6A8F1E1280A87B4EBD424734FB0FE010B043D22D6B7AD26514EB396271F4916"));
            }
        };
    }

    public static <T0, T1, T2> FuncN<Void> fromAction(final Action3<? super T0, ? super T1, ? super T2> action3) {
        return new FuncN<Void>() { // from class: rxc.functions.Functions.14
            @Override // rxc.functions.FuncN
            public Void call(Object... objArr) {
                if (objArr.length == 3) {
                    Action3.this.call(objArr[0], objArr[1], objArr[2]);
                    return null;
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("E6A8F1E1280A87B4EBD424734FB0FE014D939DEA8F8C40B2D66E6FFC393F1FA9"));
            }
        };
    }
}
