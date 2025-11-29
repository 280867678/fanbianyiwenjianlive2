package com.amazonaws.auth.policy.internal;

import com.amazonaws.auth.policy.Action;
import com.amazonaws.auth.policy.Condition;
import com.amazonaws.auth.policy.Policy;
import com.amazonaws.auth.policy.Principal;
import com.amazonaws.auth.policy.Resource;
import com.amazonaws.auth.policy.Statement;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class JsonPolicyWriter {

    /* renamed from: c */
    private static final Log f6156c = LogFactory.m65836a("com.amazonaws.auth.policy");

    /* renamed from: a */
    private AwsJsonWriter f6157a;

    /* renamed from: b */
    private final Writer f6158b = new StringWriter();

    /* renamed from: a */
    private boolean m66082a(Object obj) {
        return obj != null;
    }

    public JsonPolicyWriter() {
        this.f6157a = null;
        this.f6157a = JsonUtils.m61772a(this.f6158b);
    }

    /* renamed from: a */
    public String m66083a(Policy policy) {
        try {
            if (m66082a((Object) policy)) {
                try {
                    String b = m66076b(policy);
                    try {
                        this.f6158b.close();
                    } catch (Exception unused) {
                    }
                    return b;
                } catch (Exception e) {
                    throw new IllegalArgumentException("Unable to serialize policy to JSON string: " + e.getMessage(), e);
                }
            } else {
                throw new IllegalArgumentException("Policy cannot be null");
            }
        } catch (Throwable th) {
            try {
                this.f6158b.close();
            } catch (Exception unused2) {
            }
            throw th;
        }
    }

    /* renamed from: b */
    private String m66076b(Policy policy) throws IOException {
        this.f6157a.mo61780c();
        m66080a("Version", policy.m66124b());
        if (m66082a(policy.m66128a())) {
            m66080a("Id", policy.m66128a());
        }
        m66075b(JsonDocumentFields.f6143c);
        for (Statement statement : policy.m66122c()) {
            this.f6157a.mo61780c();
            if (m66082a(statement.m66115a())) {
                m66080a(JsonDocumentFields.f6146f, statement.m66115a());
            }
            m66080a(JsonDocumentFields.f6144d, statement.m66106b().toString());
            List<Principal> f = statement.m66098f();
            if (m66082a(f) && !f.isEmpty()) {
                m66072d(f);
            }
            List<Action> c = statement.m66102c();
            if (m66082a(c) && !c.isEmpty()) {
                m66073c(c);
            }
            List<Resource> d = statement.m66100d();
            if (m66082a(d) && !d.isEmpty()) {
                m66074b(d);
            }
            List<Condition> e = statement.m66099e();
            if (m66082a((Object) e) && !e.isEmpty()) {
                m66078a(e);
            }
            this.f6157a.mo61779d();
        }
        m66077b();
        this.f6157a.mo61779d();
        this.f6157a.mo61777f();
        return this.f6158b.toString();
    }

    /* renamed from: a */
    private void m66078a(List<Condition> list) throws IOException {
        Map<String, ConditionsByKey> f = m66070f(list);
        m66081a(JsonDocumentFields.f6150j);
        for (Map.Entry<String, ConditionsByKey> entry : f.entrySet()) {
            ConditionsByKey conditionsByKey = f.get(entry.getKey());
            m66081a(entry.getKey());
            for (String str : conditionsByKey.m66065b()) {
                m66079a(str, conditionsByKey.m66064b(str));
            }
            m66084a();
        }
        m66084a();
    }

    /* renamed from: b */
    private void m66074b(List<Resource> list) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (Resource resource : list) {
            arrayList.add(resource.m66116a());
        }
        m66079a(JsonDocumentFields.f6149i, arrayList);
    }

    /* renamed from: c */
    private void m66073c(List<Action> list) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (Action action : list) {
            arrayList.add(action.getActionName());
        }
        m66079a(JsonDocumentFields.f6148h, arrayList);
    }

    /* renamed from: d */
    private void m66072d(List<Principal> list) throws IOException {
        if (list.size() != 1 || !list.get(0).equals(Principal.f6105d)) {
            m66081a(JsonDocumentFields.f6147g);
            Map<String, List<String>> e = m66071e(list);
            for (Map.Entry<String, List<String>> entry : e.entrySet()) {
                List<String> list2 = e.get(entry.getKey());
                if (list2.size() == 1) {
                    m66080a(entry.getKey(), list2.get(0));
                } else {
                    m66079a(entry.getKey(), list2);
                }
            }
            m66084a();
            return;
        }
        m66080a(JsonDocumentFields.f6147g, Principal.f6105d.m66117b());
    }

    /* renamed from: e */
    private Map<String, List<String>> m66071e(List<Principal> list) {
        HashMap hashMap = new HashMap();
        for (Principal principal : list) {
            String a = principal.m66118a();
            if (!hashMap.containsKey(a)) {
                hashMap.put(a, new ArrayList());
            }
            ((List) hashMap.get(a)).add(principal.m66117b());
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class ConditionsByKey {

        /* renamed from: a */
        private Map<String, List<String>> f6159a = new HashMap();

        /* renamed from: a */
        public Map<String, List<String>> m66069a() {
            return this.f6159a;
        }

        /* renamed from: a */
        public void m66066a(Map<String, List<String>> map) {
            this.f6159a = map;
        }

        /* renamed from: a */
        public boolean m66068a(String str) {
            return this.f6159a.containsKey(str);
        }

        /* renamed from: b */
        public List<String> m66064b(String str) {
            return this.f6159a.get(str);
        }

        /* renamed from: b */
        public Set<String> m66065b() {
            return this.f6159a.keySet();
        }

        /* renamed from: a */
        public void m66067a(String str, List<String> list) {
            List<String> b = m66064b(str);
            if (b == null) {
                this.f6159a.put(str, new ArrayList(list));
            } else {
                b.addAll(list);
            }
        }
    }

    /* renamed from: f */
    private Map<String, ConditionsByKey> m66070f(List<Condition> list) {
        HashMap hashMap = new HashMap();
        for (Condition condition : list) {
            String a = condition.m66138a();
            String b = condition.m66134b();
            if (!hashMap.containsKey(a)) {
                hashMap.put(a, new ConditionsByKey());
            }
            ((ConditionsByKey) hashMap.get(a)).m66067a(b, condition.m66131c());
        }
        return hashMap;
    }

    /* renamed from: a */
    private void m66079a(String str, List<String> list) throws IOException {
        m66075b(str);
        for (String str2 : list) {
            this.f6157a.mo61781b(str2);
        }
        m66077b();
    }

    /* renamed from: a */
    private void m66081a(String str) throws IOException {
        this.f6157a.mo61786a(str);
        this.f6157a.mo61780c();
    }

    /* renamed from: a */
    private void m66084a() throws IOException {
        this.f6157a.mo61779d();
    }

    /* renamed from: b */
    private void m66075b(String str) throws IOException {
        this.f6157a.mo61786a(str);
        this.f6157a.mo61790a();
    }

    /* renamed from: b */
    private void m66077b() throws IOException {
        this.f6157a.mo61782b();
    }

    /* renamed from: a */
    private void m66080a(String str, String str2) throws IOException {
        this.f6157a.mo61786a(str);
        this.f6157a.mo61781b(str2);
    }
}
