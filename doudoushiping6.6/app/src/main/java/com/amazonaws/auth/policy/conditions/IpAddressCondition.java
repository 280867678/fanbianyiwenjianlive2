package com.amazonaws.auth.policy.conditions;

import com.amazonaws.auth.policy.Condition;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class IpAddressCondition extends Condition {

    /* loaded from: classes2.dex */
    public enum IpAddressComparisonType {
        IpAddress,
        NotIpAddress
    }

    public IpAddressCondition(String str) {
        this(IpAddressComparisonType.IpAddress, str);
    }

    public IpAddressCondition(IpAddressComparisonType ipAddressComparisonType, String str) {
        this.f6095a = ipAddressComparisonType.toString();
        this.f6096b = ConditionFactory.f6124c;
        this.f6097c = Arrays.asList(str);
    }
}
