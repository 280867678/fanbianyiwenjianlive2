package com.amazonaws.auth.policy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class Statement {

    /* renamed from: b */
    private Effect f6113b;

    /* renamed from: e */
    private List<Resource> f6116e;

    /* renamed from: c */
    private List<Principal> f6114c = new ArrayList();

    /* renamed from: d */
    private List<Action> f6115d = new ArrayList();

    /* renamed from: f */
    private List<Condition> f6117f = new ArrayList();

    /* renamed from: a */
    private String f6112a = null;

    /* loaded from: classes2.dex */
    public enum Effect {
        Allow,
        Deny
    }

    public Statement(Effect effect) {
        this.f6113b = effect;
    }

    /* renamed from: a */
    public String m66115a() {
        return this.f6112a;
    }

    /* renamed from: a */
    public void m66113a(String str) {
        this.f6112a = str;
    }

    /* renamed from: b */
    public Statement m66105b(String str) {
        m66113a(str);
        return this;
    }

    /* renamed from: b */
    public Effect m66106b() {
        return this.f6113b;
    }

    /* renamed from: a */
    public void m66114a(Effect effect) {
        this.f6113b = effect;
    }

    /* renamed from: c */
    public List<Action> m66102c() {
        return this.f6115d;
    }

    /* renamed from: a */
    public void m66112a(Collection<Action> collection) {
        this.f6115d = new ArrayList(collection);
    }

    /* renamed from: a */
    public Statement m66110a(Action... actionArr) {
        m66112a((Collection<Action>) Arrays.asList(actionArr));
        return this;
    }

    /* renamed from: d */
    public List<Resource> m66100d() {
        return this.f6116e;
    }

    /* renamed from: b */
    public void m66104b(Collection<Resource> collection) {
        this.f6116e = new ArrayList(collection);
    }

    /* renamed from: a */
    public Statement m66107a(Resource... resourceArr) {
        m66104b(Arrays.asList(resourceArr));
        return this;
    }

    /* renamed from: e */
    public List<Condition> m66099e() {
        return this.f6117f;
    }

    /* renamed from: a */
    public void m66111a(List<Condition> list) {
        this.f6117f = list;
    }

    /* renamed from: a */
    public Statement m66109a(Condition... conditionArr) {
        m66111a(Arrays.asList(conditionArr));
        return this;
    }

    /* renamed from: f */
    public List<Principal> m66098f() {
        return this.f6114c;
    }

    /* renamed from: c */
    public void m66101c(Collection<Principal> collection) {
        this.f6114c = new ArrayList(collection);
    }

    /* renamed from: a */
    public void m66108a(Principal... principalArr) {
        m66101c(new ArrayList(Arrays.asList(principalArr)));
    }

    /* renamed from: b */
    public Statement m66103b(Principal... principalArr) {
        m66108a(principalArr);
        return this;
    }
}
