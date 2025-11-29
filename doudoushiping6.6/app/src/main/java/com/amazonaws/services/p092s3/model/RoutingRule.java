package com.amazonaws.services.p092s3.model;

/* renamed from: com.amazonaws.services.s3.model.RoutingRule */
/* loaded from: classes2.dex */
public class RoutingRule {

    /* renamed from: a */
    RoutingRuleCondition f8788a;

    /* renamed from: b */
    RedirectRule f8789b;

    /* renamed from: a */
    public void m62543a(RoutingRuleCondition routingRuleCondition) {
        this.f8788a = routingRuleCondition;
    }

    /* renamed from: a */
    public RoutingRuleCondition m62545a() {
        return this.f8788a;
    }

    /* renamed from: b */
    public RoutingRule m62540b(RoutingRuleCondition routingRuleCondition) {
        m62543a(routingRuleCondition);
        return this;
    }

    /* renamed from: a */
    public void m62544a(RedirectRule redirectRule) {
        this.f8789b = redirectRule;
    }

    /* renamed from: b */
    public RedirectRule m62542b() {
        return this.f8789b;
    }

    /* renamed from: b */
    public RoutingRule m62541b(RedirectRule redirectRule) {
        m62544a(redirectRule);
        return this;
    }
}
