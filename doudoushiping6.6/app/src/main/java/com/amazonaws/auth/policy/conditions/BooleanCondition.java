package com.amazonaws.auth.policy.conditions;

import com.amazonaws.auth.policy.Condition;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class BooleanCondition extends Condition {
    public BooleanCondition(String str, boolean z) {
        this.f6095a = "Bool";
        this.f6096b = str;
        this.f6097c = Arrays.asList(Boolean.toString(z));
    }
}
