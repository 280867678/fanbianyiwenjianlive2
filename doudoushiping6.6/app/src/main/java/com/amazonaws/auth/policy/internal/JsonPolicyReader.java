package com.amazonaws.auth.policy.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.auth.policy.Action;
import com.amazonaws.auth.policy.Condition;
import com.amazonaws.auth.policy.Policy;
import com.amazonaws.auth.policy.Principal;
import com.amazonaws.auth.policy.Resource;
import com.amazonaws.auth.policy.Statement;
import com.amazonaws.util.json.AwsJsonReader;
import com.amazonaws.util.json.JsonUtils;
import java.io.IOException;
import java.io.StringReader;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public class JsonPolicyReader {

    /* renamed from: a */
    private static final String f6151a = "AWS";

    /* renamed from: b */
    private static final String f6152b = "Service";

    /* renamed from: c */
    private static final String f6153c = "Federated";

    /* renamed from: d */
    private AwsJsonReader f6154d;

    /* renamed from: a */
    public Policy m66091a(String str) {
        if (str != null) {
            this.f6154d = JsonUtils.m61773a(new StringReader(str));
            Policy policy = new Policy();
            LinkedList linkedList = new LinkedList();
            try {
                try {
                    this.f6154d.mo61801c();
                    while (this.f6154d.mo61798f()) {
                        String g = this.f6154d.mo61797g();
                        if ("Id".equals(g)) {
                            policy.m66127a(this.f6154d.mo61796h());
                        } else if (JsonDocumentFields.f6143c.equals(g)) {
                            this.f6154d.mo61804a();
                            while (this.f6154d.mo61798f()) {
                                linkedList.add(m66092a(this.f6154d));
                            }
                            this.f6154d.mo61802b();
                        } else {
                            this.f6154d.mo61794j();
                        }
                    }
                    this.f6154d.mo61800d();
                    try {
                        this.f6154d.mo61793k();
                    } catch (IOException unused) {
                    }
                    policy.m66126a(linkedList);
                    return policy;
                } catch (Throwable th) {
                    try {
                        this.f6154d.mo61793k();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
            } catch (Exception e) {
                throw new IllegalArgumentException("Unable to generate policy object fron JSON string " + e.getMessage(), e);
            }
        } else {
            throw new IllegalArgumentException("JSON string cannot be null");
        }
    }

    /* renamed from: a */
    private Statement m66092a(AwsJsonReader awsJsonReader) throws IOException {
        Statement statement = new Statement(null);
        awsJsonReader.mo61801c();
        while (awsJsonReader.mo61798f()) {
            String g = awsJsonReader.mo61797g();
            if (JsonDocumentFields.f6144d.equals(g)) {
                statement.m66114a(Statement.Effect.valueOf(awsJsonReader.mo61796h()));
            } else if (JsonDocumentFields.f6146f.equals(g)) {
                statement.m66113a(awsJsonReader.mo61796h());
            } else if (JsonDocumentFields.f6148h.equals(g)) {
                statement.m66112a(m66088b(awsJsonReader));
            } else if (JsonDocumentFields.f6149i.equals(g)) {
                statement.m66104b(m66087c(awsJsonReader));
            } else if (JsonDocumentFields.f6147g.equals(g)) {
                statement.m66101c(m66086d(awsJsonReader));
            } else if (JsonDocumentFields.f6150j.equals(g)) {
                statement.m66111a(m66085e(awsJsonReader));
            } else {
                awsJsonReader.mo61794j();
            }
        }
        awsJsonReader.mo61800d();
        if (statement.m66106b() == null) {
            return null;
        }
        return statement;
    }

    /* renamed from: b */
    private List<Action> m66088b(AwsJsonReader awsJsonReader) throws IOException {
        LinkedList linkedList = new LinkedList();
        if (awsJsonReader.mo61799e()) {
            awsJsonReader.mo61804a();
            while (awsJsonReader.mo61798f()) {
                linkedList.add(new NamedAction(awsJsonReader.mo61796h()));
            }
            awsJsonReader.mo61802b();
        } else {
            linkedList.add(new NamedAction(awsJsonReader.mo61796h()));
        }
        return linkedList;
    }

    /* renamed from: c */
    private List<Resource> m66087c(AwsJsonReader awsJsonReader) throws IOException {
        LinkedList linkedList = new LinkedList();
        if (awsJsonReader.mo61799e()) {
            awsJsonReader.mo61804a();
            while (awsJsonReader.mo61798f()) {
                linkedList.add(new Resource(awsJsonReader.mo61796h()));
            }
            awsJsonReader.mo61802b();
        } else {
            linkedList.add(new Resource(awsJsonReader.mo61796h()));
        }
        return linkedList;
    }

    /* renamed from: d */
    private List<Principal> m66086d(AwsJsonReader awsJsonReader) throws IOException {
        LinkedList linkedList = new LinkedList();
        if (awsJsonReader.mo61799e()) {
            awsJsonReader.mo61801c();
            while (awsJsonReader.mo61798f()) {
                String g = awsJsonReader.mo61797g();
                if (awsJsonReader.mo61799e()) {
                    awsJsonReader.mo61804a();
                    while (awsJsonReader.mo61798f()) {
                        linkedList.add(m66090a(g, awsJsonReader.mo61796h()));
                    }
                    awsJsonReader.mo61802b();
                } else {
                    linkedList.add(m66090a(g, awsJsonReader.mo61796h()));
                }
            }
            awsJsonReader.mo61800d();
        } else {
            String h = awsJsonReader.mo61796h();
            if ("*".equals(h)) {
                linkedList.add(Principal.f6105d);
            } else {
                throw new IllegalArgumentException("Invalid principals: " + h);
            }
        }
        return linkedList;
    }

    /* renamed from: a */
    private Principal m66090a(String str, String str2) {
        if (str.equalsIgnoreCase(f6151a)) {
            return new Principal(str2);
        }
        if (str.equalsIgnoreCase(f6152b)) {
            return new Principal(str, str2);
        }
        if (!str.equalsIgnoreCase(f6153c)) {
            throw new AmazonClientException("Schema " + str + " is not a valid value for the principal.");
        } else if (Principal.WebIdentityProviders.fromString(str2) != null) {
            return new Principal(Principal.WebIdentityProviders.fromString(str2));
        } else {
            return new Principal(f6153c, str2);
        }
    }

    /* renamed from: e */
    private List<Condition> m66085e(AwsJsonReader awsJsonReader) throws IOException {
        LinkedList linkedList = new LinkedList();
        awsJsonReader.mo61801c();
        while (awsJsonReader.mo61798f()) {
            m66089a(linkedList, awsJsonReader.mo61797g(), awsJsonReader);
        }
        awsJsonReader.mo61800d();
        return linkedList;
    }

    /* renamed from: a */
    private void m66089a(List<Condition> list, String str, AwsJsonReader awsJsonReader) throws IOException {
        awsJsonReader.mo61801c();
        while (awsJsonReader.mo61798f()) {
            String g = awsJsonReader.mo61797g();
            LinkedList linkedList = new LinkedList();
            if (awsJsonReader.mo61799e()) {
                awsJsonReader.mo61804a();
                while (awsJsonReader.mo61798f()) {
                    linkedList.add(awsJsonReader.mo61796h());
                }
                awsJsonReader.mo61802b();
            } else {
                linkedList.add(awsJsonReader.mo61796h());
            }
            list.add(new Condition().m66130c(str).m66129d(g).m66132b(linkedList));
        }
        awsJsonReader.mo61800d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class NamedAction implements Action {

        /* renamed from: a */
        private final String f6155a;

        public NamedAction(String str) {
            this.f6155a = str;
        }

        @Override // com.amazonaws.auth.policy.Action
        public String getActionName() {
            return this.f6155a;
        }
    }
}
