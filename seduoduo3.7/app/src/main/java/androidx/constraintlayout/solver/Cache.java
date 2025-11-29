package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.Pools;

/* loaded from: classes.dex */
public class Cache {

    /* renamed from: a */
    public Pools.Pool<ArrayRow> f2087a = new Pools.SimplePool(256);

    /* renamed from: b */
    public Pools.Pool<ArrayRow> f2088b = new Pools.SimplePool(256);

    /* renamed from: c */
    public Pools.Pool<SolverVariable> f2089c = new Pools.SimplePool(256);

    /* renamed from: d */
    public SolverVariable[] f2090d = new SolverVariable[32];
}
