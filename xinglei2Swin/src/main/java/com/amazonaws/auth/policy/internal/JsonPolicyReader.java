package com.amazonaws.auth.policy.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.auth.policy.Action;
import com.amazonaws.auth.policy.Condition;
import com.amazonaws.auth.policy.Principal;
import com.amazonaws.auth.policy.Principal.WebIdentityProviders;
import com.amazonaws.auth.policy.Resource;
import com.amazonaws.auth.policy.Statement;
import com.amazonaws.auth.policy.Statement.Effect;
import com.amazonaws.util.json.AwsJsonReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

public class JsonPolicyReader {
    private static final String PRINCIPAL_SCHEMA_SERVICE = "Service";
    private static final String PRINCIPAL_SCHEMA_USER = "AWS";
    private static final String PRINICIPAL_SCHEMA_FEDERATED = "Federated";
    private AwsJsonReader reader;

    private static class NamedAction implements Action {
        private final String actionName;

        public NamedAction(String str) {
            this.actionName = str;
        }

        public String getActionName() {
            return this.actionName;
        }
    }

    public com.amazonaws.auth.policy.Policy createPolicyFromJsonString(java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        if (r4 == 0) goto L_0x0099;
    L_0x0002:
        r0 = new java.io.StringReader;
        r0.<init>(r4);
        r4 = com.amazonaws.util.json.JsonUtils.getJsonReader(r0);
        r3.reader = r4;
        r4 = new com.amazonaws.auth.policy.Policy;
        r4.<init>();
        r0 = new java.util.LinkedList;
        r0.<init>();
        r1 = r3.reader;	 Catch:{ Exception -> 0x0077 }
        r1.beginObject();	 Catch:{ Exception -> 0x0077 }
    L_0x001c:
        r1 = r3.reader;	 Catch:{ Exception -> 0x0077 }
        r1 = r1.hasNext();	 Catch:{ Exception -> 0x0077 }
        if (r1 == 0) goto L_0x0067;	 Catch:{ Exception -> 0x0077 }
    L_0x0024:
        r1 = r3.reader;	 Catch:{ Exception -> 0x0077 }
        r1 = r1.nextName();	 Catch:{ Exception -> 0x0077 }
        r2 = "Id";	 Catch:{ Exception -> 0x0077 }
        r2 = r2.equals(r1);	 Catch:{ Exception -> 0x0077 }
        if (r2 == 0) goto L_0x003c;	 Catch:{ Exception -> 0x0077 }
    L_0x0032:
        r1 = r3.reader;	 Catch:{ Exception -> 0x0077 }
        r1 = r1.nextString();	 Catch:{ Exception -> 0x0077 }
        r4.setId(r1);	 Catch:{ Exception -> 0x0077 }
        goto L_0x001c;	 Catch:{ Exception -> 0x0077 }
    L_0x003c:
        r2 = "Statement";	 Catch:{ Exception -> 0x0077 }
        r1 = r2.equals(r1);	 Catch:{ Exception -> 0x0077 }
        if (r1 == 0) goto L_0x0061;	 Catch:{ Exception -> 0x0077 }
    L_0x0044:
        r1 = r3.reader;	 Catch:{ Exception -> 0x0077 }
        r1.beginArray();	 Catch:{ Exception -> 0x0077 }
    L_0x0049:
        r1 = r3.reader;	 Catch:{ Exception -> 0x0077 }
        r1 = r1.hasNext();	 Catch:{ Exception -> 0x0077 }
        if (r1 == 0) goto L_0x005b;	 Catch:{ Exception -> 0x0077 }
    L_0x0051:
        r1 = r3.reader;	 Catch:{ Exception -> 0x0077 }
        r1 = r3.statementOf(r1);	 Catch:{ Exception -> 0x0077 }
        r0.add(r1);	 Catch:{ Exception -> 0x0077 }
        goto L_0x0049;	 Catch:{ Exception -> 0x0077 }
    L_0x005b:
        r1 = r3.reader;	 Catch:{ Exception -> 0x0077 }
        r1.endArray();	 Catch:{ Exception -> 0x0077 }
        goto L_0x001c;	 Catch:{ Exception -> 0x0077 }
    L_0x0061:
        r1 = r3.reader;	 Catch:{ Exception -> 0x0077 }
        r1.skipValue();	 Catch:{ Exception -> 0x0077 }
        goto L_0x001c;	 Catch:{ Exception -> 0x0077 }
    L_0x0067:
        r1 = r3.reader;	 Catch:{ Exception -> 0x0077 }
        r1.endObject();	 Catch:{ Exception -> 0x0077 }
        r1 = r3.reader;	 Catch:{ IOException -> 0x0071 }
        r1.close();	 Catch:{ IOException -> 0x0071 }
    L_0x0071:
        r4.setStatements(r0);
        return r4;
    L_0x0075:
        r4 = move-exception;
        goto L_0x0093;
    L_0x0077:
        r4 = move-exception;
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0075 }
        r0.<init>();	 Catch:{ all -> 0x0075 }
        r1 = "Unable to generate policy object fron JSON string ";	 Catch:{ all -> 0x0075 }
        r0.append(r1);	 Catch:{ all -> 0x0075 }
        r1 = r4.getMessage();	 Catch:{ all -> 0x0075 }
        r0.append(r1);	 Catch:{ all -> 0x0075 }
        r0 = r0.toString();	 Catch:{ all -> 0x0075 }
        r1 = new java.lang.IllegalArgumentException;	 Catch:{ all -> 0x0075 }
        r1.<init>(r0, r4);	 Catch:{ all -> 0x0075 }
        throw r1;	 Catch:{ all -> 0x0075 }
    L_0x0093:
        r0 = r3.reader;	 Catch:{ IOException -> 0x0098 }
        r0.close();	 Catch:{ IOException -> 0x0098 }
    L_0x0098:
        throw r4;
    L_0x0099:
        r4 = new java.lang.IllegalArgumentException;
        r0 = "JSON string cannot be null";
        r4.<init>(r0);
        goto L_0x00a2;
    L_0x00a1:
        throw r4;
    L_0x00a2:
        goto L_0x00a1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.auth.policy.internal.JsonPolicyReader.createPolicyFromJsonString(java.lang.String):com.amazonaws.auth.policy.Policy");
    }

    private Statement statementOf(AwsJsonReader awsJsonReader) throws IOException {
        Statement statement = new Statement(null);
        awsJsonReader.beginObject();
        while (awsJsonReader.hasNext()) {
            String nextName = awsJsonReader.nextName();
            if (JsonDocumentFields.STATEMENT_EFFECT.equals(nextName)) {
                statement.setEffect(Effect.valueOf(awsJsonReader.nextString()));
            } else if (JsonDocumentFields.STATEMENT_ID.equals(nextName)) {
                statement.setId(awsJsonReader.nextString());
            } else if (JsonDocumentFields.ACTION.equals(nextName)) {
                statement.setActions(actionsOf(awsJsonReader));
            } else if (JsonDocumentFields.RESOURCE.equals(nextName)) {
                statement.setResources(resourcesOf(awsJsonReader));
            } else if (JsonDocumentFields.PRINCIPAL.equals(nextName)) {
                statement.setPrincipals(principalOf(awsJsonReader));
            } else if (JsonDocumentFields.CONDITION.equals(nextName)) {
                statement.setConditions(conditionsOf(awsJsonReader));
            } else {
                awsJsonReader.skipValue();
            }
        }
        awsJsonReader.endObject();
        return statement.getEffect() == null ? null : statement;
    }

    private List<Action> actionsOf(AwsJsonReader awsJsonReader) throws IOException {
        List<Action> linkedList = new LinkedList();
        if (awsJsonReader.isContainer()) {
            awsJsonReader.beginArray();
            while (awsJsonReader.hasNext()) {
                linkedList.add(new NamedAction(awsJsonReader.nextString()));
            }
            awsJsonReader.endArray();
        } else {
            linkedList.add(new NamedAction(awsJsonReader.nextString()));
        }
        return linkedList;
    }

    private List<Resource> resourcesOf(AwsJsonReader awsJsonReader) throws IOException {
        List<Resource> linkedList = new LinkedList();
        if (awsJsonReader.isContainer()) {
            awsJsonReader.beginArray();
            while (awsJsonReader.hasNext()) {
                linkedList.add(new Resource(awsJsonReader.nextString()));
            }
            awsJsonReader.endArray();
        } else {
            linkedList.add(new Resource(awsJsonReader.nextString()));
        }
        return linkedList;
    }

    private List<Principal> principalOf(AwsJsonReader awsJsonReader) throws IOException {
        List<Principal> linkedList = new LinkedList();
        if (awsJsonReader.isContainer()) {
            awsJsonReader.beginObject();
            while (awsJsonReader.hasNext()) {
                String nextName = awsJsonReader.nextName();
                if (awsJsonReader.isContainer()) {
                    awsJsonReader.beginArray();
                    while (awsJsonReader.hasNext()) {
                        linkedList.add(createPrincipal(nextName, awsJsonReader.nextString()));
                    }
                    awsJsonReader.endArray();
                } else {
                    linkedList.add(createPrincipal(nextName, awsJsonReader.nextString()));
                }
            }
            awsJsonReader.endObject();
        } else {
            awsJsonReader = awsJsonReader.nextString();
            if ("*".equals(awsJsonReader)) {
                linkedList.add(Principal.All);
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid principals: ");
                stringBuilder.append(awsJsonReader);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return linkedList;
    }

    private Principal createPrincipal(String str, String str2) {
        if (str.equalsIgnoreCase(PRINCIPAL_SCHEMA_USER)) {
            return new Principal(str2);
        }
        if (str.equalsIgnoreCase(PRINCIPAL_SCHEMA_SERVICE)) {
            return new Principal(str, str2);
        }
        String str3 = PRINICIPAL_SCHEMA_FEDERATED;
        if (!str.equalsIgnoreCase(str3)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Schema ");
            stringBuilder.append(str);
            stringBuilder.append(" is not a valid value for the principal.");
            throw new AmazonClientException(stringBuilder.toString());
        } else if (WebIdentityProviders.fromString(str2) != null) {
            return new Principal(WebIdentityProviders.fromString(str2));
        } else {
            return new Principal(str3, str2);
        }
    }

    private List<Condition> conditionsOf(AwsJsonReader awsJsonReader) throws IOException {
        List<Condition> linkedList = new LinkedList();
        awsJsonReader.beginObject();
        while (awsJsonReader.hasNext()) {
            convertConditionRecord(linkedList, awsJsonReader.nextName(), awsJsonReader);
        }
        awsJsonReader.endObject();
        return linkedList;
    }

    private void convertConditionRecord(List<Condition> list, String str, AwsJsonReader awsJsonReader) throws IOException {
        awsJsonReader.beginObject();
        while (awsJsonReader.hasNext()) {
            String nextName = awsJsonReader.nextName();
            List linkedList = new LinkedList();
            if (awsJsonReader.isContainer()) {
                awsJsonReader.beginArray();
                while (awsJsonReader.hasNext()) {
                    linkedList.add(awsJsonReader.nextString());
                }
                awsJsonReader.endArray();
            } else {
                linkedList.add(awsJsonReader.nextString());
            }
            list.add(new Condition().withType(str).withConditionKey(nextName).withValues(linkedList));
        }
        awsJsonReader.endObject();
    }
}
