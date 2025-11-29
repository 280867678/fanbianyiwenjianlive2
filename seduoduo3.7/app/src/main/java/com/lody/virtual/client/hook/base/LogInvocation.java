package com.lody.virtual.client.hook.base;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes2.dex */
public @interface LogInvocation {

    /* loaded from: classes2.dex */
    public enum Condition {
        NEVER { // from class: com.lody.virtual.client.hook.base.LogInvocation.Condition.1
            @Override // com.lody.virtual.client.hook.base.LogInvocation.Condition
            public int getLogLevel(boolean z, boolean z2) {
                return -1;
            }
        },
        ALWAYS { // from class: com.lody.virtual.client.hook.base.LogInvocation.Condition.2
            @Override // com.lody.virtual.client.hook.base.LogInvocation.Condition
            public int getLogLevel(boolean z, boolean z2) {
                return z2 ? 5 : 4;
            }
        },
        ON_ERROR { // from class: com.lody.virtual.client.hook.base.LogInvocation.Condition.3
            @Override // com.lody.virtual.client.hook.base.LogInvocation.Condition
            public int getLogLevel(boolean z, boolean z2) {
                return z2 ? 5 : -1;
            }
        },
        NOT_HOOKED { // from class: com.lody.virtual.client.hook.base.LogInvocation.Condition.4
            @Override // com.lody.virtual.client.hook.base.LogInvocation.Condition
            public int getLogLevel(boolean z, boolean z2) {
                if (z) {
                    return -1;
                }
                return z2 ? 5 : 4;
            }
        };

        public abstract int getLogLevel(boolean z, boolean z2);
    }

    Condition value() default Condition.ALWAYS;
}
