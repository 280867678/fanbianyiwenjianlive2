package com.kwad.sdk.api.loader;

/* loaded from: classes6.dex */
final class SecurityChecker {

    /* renamed from: a  reason: collision with root package name */
    static volatile State f3054a;

    /* loaded from: classes6.dex */
    public enum State {
        INIT,
        DATA_VALID,
        MD5,
        SUCCESS
    }

    /* loaded from: classes6.dex */
    public interface a {
        void a(boolean z, State state);
    }
}
