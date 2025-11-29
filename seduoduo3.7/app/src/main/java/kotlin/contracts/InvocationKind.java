package kotlin.contracts;

import kotlin.internal.ContractsDsl;

/* compiled from: ContractBuilder.kt */
@ContractsDsl
@ExperimentalContracts
/* loaded from: classes.dex */
public enum InvocationKind {
    AT_MOST_ONCE,
    AT_LEAST_ONCE,
    EXACTLY_ONCE,
    UNKNOWN
}
