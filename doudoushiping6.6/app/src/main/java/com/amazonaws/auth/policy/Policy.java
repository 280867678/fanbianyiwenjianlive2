package com.amazonaws.auth.policy;

import com.amazonaws.auth.policy.internal.JsonPolicyReader;
import com.amazonaws.auth.policy.internal.JsonPolicyWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes2.dex */
public class Policy {

    /* renamed from: a */
    private static final String f6098a = "2012-10-17";

    /* renamed from: b */
    private String f6099b;

    /* renamed from: c */
    private String f6100c;

    /* renamed from: d */
    private List<Statement> f6101d;

    public Policy() {
        this.f6100c = f6098a;
        this.f6101d = new ArrayList();
    }

    public Policy(String str) {
        this.f6100c = f6098a;
        this.f6101d = new ArrayList();
        this.f6099b = str;
    }

    public Policy(String str, Collection<Statement> collection) {
        this(str);
        m66126a(collection);
    }

    /* renamed from: a */
    public String m66128a() {
        return this.f6099b;
    }

    /* renamed from: a */
    public void m66127a(String str) {
        this.f6099b = str;
    }

    /* renamed from: b */
    public Policy m66123b(String str) {
        m66127a(str);
        return this;
    }

    /* renamed from: b */
    public String m66124b() {
        return this.f6100c;
    }

    /* renamed from: c */
    public Collection<Statement> m66122c() {
        return this.f6101d;
    }

    /* renamed from: a */
    public void m66126a(Collection<Statement> collection) {
        this.f6101d = new ArrayList(collection);
        m66119e();
    }

    /* renamed from: a */
    public Policy m66125a(Statement... statementArr) {
        m66126a(Arrays.asList(statementArr));
        return this;
    }

    /* renamed from: d */
    public String m66120d() {
        return new JsonPolicyWriter().m66083a(this);
    }

    /* renamed from: c */
    public static Policy m66121c(String str) {
        return new JsonPolicyReader().m66091a(str);
    }

    /* renamed from: e */
    private void m66119e() {
        HashSet hashSet = new HashSet();
        for (Statement statement : this.f6101d) {
            if (statement.m66115a() != null) {
                hashSet.add(statement.m66115a());
            }
        }
        int i = 0;
        for (Statement statement2 : this.f6101d) {
            if (statement2.m66115a() == null) {
                do {
                    i++;
                } while (hashSet.contains(Integer.toString(i)));
                statement2.m66113a(Integer.toString(i));
            }
        }
    }
}
