package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public interface Service {

    @Beta
    /* loaded from: classes2.dex */
    public static abstract class Listener {
        /* renamed from: a */
        public void mo16748a() {
        }

        /* renamed from: a */
        public void mo16747a(State state) {
        }

        /* renamed from: a */
        public void mo16746a(State state, Throwable th) {
        }

        /* renamed from: b */
        public void mo16745b() {
        }

        /* renamed from: b */
        public void mo16744b(State state) {
        }
    }

    @Beta
    /* loaded from: classes2.dex */
    public enum State {
        NEW { // from class: com.google.common.util.concurrent.Service.State.1
            @Override // com.google.common.util.concurrent.Service.State
            /* renamed from: c */
            public boolean mo16758c() {
                return false;
            }
        },
        STARTING { // from class: com.google.common.util.concurrent.Service.State.2
            @Override // com.google.common.util.concurrent.Service.State
            /* renamed from: c */
            public boolean mo16758c() {
                return false;
            }
        },
        RUNNING { // from class: com.google.common.util.concurrent.Service.State.3
            @Override // com.google.common.util.concurrent.Service.State
            /* renamed from: c */
            public boolean mo16758c() {
                return false;
            }
        },
        STOPPING { // from class: com.google.common.util.concurrent.Service.State.4
            @Override // com.google.common.util.concurrent.Service.State
            /* renamed from: c */
            public boolean mo16758c() {
                return false;
            }
        },
        TERMINATED { // from class: com.google.common.util.concurrent.Service.State.5
            @Override // com.google.common.util.concurrent.Service.State
            /* renamed from: c */
            public boolean mo16758c() {
                return true;
            }
        },
        FAILED { // from class: com.google.common.util.concurrent.Service.State.6
            @Override // com.google.common.util.concurrent.Service.State
            /* renamed from: c */
            public boolean mo16758c() {
                return true;
            }
        };

        /* renamed from: c */
        public abstract boolean mo16758c();
    }

    /* renamed from: a */
    State mo16759a();
}
