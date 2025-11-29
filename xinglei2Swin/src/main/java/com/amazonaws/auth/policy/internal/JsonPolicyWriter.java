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
import java.util.Map.Entry;
import java.util.Set;

public class JsonPolicyWriter {
    private static final Log log = LogFactory.getLog("com.amazonaws.auth.policy");
    private AwsJsonWriter jsonWriter;
    private final Writer writer;

    static class ConditionsByKey {
        private Map<String, List<String>> conditionsByKey = new HashMap();

        public Map<String, List<String>> getConditionsByKey() {
            return this.conditionsByKey;
        }

        public void setConditionsByKey(Map<String, List<String>> map) {
            this.conditionsByKey = map;
        }

        public boolean containsKey(String str) {
            return this.conditionsByKey.containsKey(str);
        }

        public List<String> getConditionsByKey(String str) {
            return (List) this.conditionsByKey.get(str);
        }

        public Set<String> keySet() {
            return this.conditionsByKey.keySet();
        }

        public void addValuesToKey(String str, List<String> list) {
            List conditionsByKey = getConditionsByKey(str);
            if (conditionsByKey == null) {
                this.conditionsByKey.put(str, new ArrayList(list));
            } else {
                conditionsByKey.addAll(list);
            }
        }
    }

    private boolean isNotNull(Object obj) {
        return obj != null;
    }

    public JsonPolicyWriter() {
        this.jsonWriter = null;
        this.writer = new StringWriter();
        this.jsonWriter = JsonUtils.getJsonWriter(this.writer);
    }

    public java.lang.String writePolicyToString(com.amazonaws.auth.policy.Policy r3) {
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
        r2 = this;
        r0 = r2.isNotNull(r3);
        if (r0 == 0) goto L_0x0034;
    L_0x0006:
        r3 = r2.jsonStringOf(r3);	 Catch:{ Exception -> 0x0012 }
        r0 = r2.writer;	 Catch:{ Exception -> 0x000f }
        r0.close();	 Catch:{ Exception -> 0x000f }
    L_0x000f:
        return r3;
    L_0x0010:
        r3 = move-exception;
        goto L_0x002e;
    L_0x0012:
        r3 = move-exception;
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0010 }
        r0.<init>();	 Catch:{ all -> 0x0010 }
        r1 = "Unable to serialize policy to JSON string: ";	 Catch:{ all -> 0x0010 }
        r0.append(r1);	 Catch:{ all -> 0x0010 }
        r1 = r3.getMessage();	 Catch:{ all -> 0x0010 }
        r0.append(r1);	 Catch:{ all -> 0x0010 }
        r0 = r0.toString();	 Catch:{ all -> 0x0010 }
        r1 = new java.lang.IllegalArgumentException;	 Catch:{ all -> 0x0010 }
        r1.<init>(r0, r3);	 Catch:{ all -> 0x0010 }
        throw r1;	 Catch:{ all -> 0x0010 }
    L_0x002e:
        r0 = r2.writer;	 Catch:{ Exception -> 0x0033 }
        r0.close();	 Catch:{ Exception -> 0x0033 }
    L_0x0033:
        throw r3;
    L_0x0034:
        r3 = new java.lang.IllegalArgumentException;
        r0 = "Policy cannot be null";
        r3.<init>(r0);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.auth.policy.internal.JsonPolicyWriter.writePolicyToString(com.amazonaws.auth.policy.Policy):java.lang.String");
    }

    private String jsonStringOf(Policy policy) throws IOException {
        this.jsonWriter.beginObject();
        writeJsonKeyValue("Version", policy.getVersion());
        if (isNotNull(policy.getId())) {
            writeJsonKeyValue(JsonDocumentFields.POLICY_ID, policy.getId());
        }
        writeJsonArrayStart(JsonDocumentFields.STATEMENT);
        for (Statement statement : policy.getStatements()) {
            this.jsonWriter.beginObject();
            if (isNotNull(statement.getId())) {
                writeJsonKeyValue(JsonDocumentFields.STATEMENT_ID, statement.getId());
            }
            writeJsonKeyValue(JsonDocumentFields.STATEMENT_EFFECT, statement.getEffect().toString());
            List principals = statement.getPrincipals();
            if (isNotNull(principals) && !principals.isEmpty()) {
                writePrincipals(principals);
            }
            principals = statement.getActions();
            if (isNotNull(principals) && !principals.isEmpty()) {
                writeActions(principals);
            }
            principals = statement.getResources();
            if (isNotNull(principals) && !principals.isEmpty()) {
                writeResources(principals);
            }
            List conditions = statement.getConditions();
            if (isNotNull(conditions) && !conditions.isEmpty()) {
                writeConditions(conditions);
            }
            this.jsonWriter.endObject();
        }
        writeJsonArrayEnd();
        this.jsonWriter.endObject();
        this.jsonWriter.flush();
        return this.writer.toString();
    }

    private void writeConditions(List<Condition> list) throws IOException {
        list = groupConditionsByTypeAndKey(list);
        writeJsonObjectStart(JsonDocumentFields.CONDITION);
        for (Entry entry : list.entrySet()) {
            ConditionsByKey conditionsByKey = (ConditionsByKey) list.get(entry.getKey());
            writeJsonObjectStart((String) entry.getKey());
            for (String str : conditionsByKey.keySet()) {
                writeJsonArray(str, conditionsByKey.getConditionsByKey(str));
            }
            writeJsonObjectEnd();
        }
        writeJsonObjectEnd();
    }

    private void writeResources(List<Resource> list) throws IOException {
        List arrayList = new ArrayList();
        for (Resource id : list) {
            arrayList.add(id.getId());
        }
        writeJsonArray(JsonDocumentFields.RESOURCE, arrayList);
    }

    private void writeActions(List<Action> list) throws IOException {
        List arrayList = new ArrayList();
        for (Action actionName : list) {
            arrayList.add(actionName.getActionName());
        }
        writeJsonArray(JsonDocumentFields.ACTION, arrayList);
    }

    private void writePrincipals(List<Principal> list) throws IOException {
        int size = list.size();
        String str = JsonDocumentFields.PRINCIPAL;
        if (size == 1 && ((Principal) list.get(0)).equals(Principal.All)) {
            writeJsonKeyValue(str, Principal.All.getId());
            return;
        }
        writeJsonObjectStart(str);
        list = groupPrincipalByScheme(list);
        for (Entry entry : list.entrySet()) {
            List list2 = (List) list.get(entry.getKey());
            if (list2.size() == 1) {
                writeJsonKeyValue((String) entry.getKey(), (String) list2.get(0));
            } else {
                writeJsonArray((String) entry.getKey(), list2);
            }
        }
        writeJsonObjectEnd();
    }

    private Map<String, List<String>> groupPrincipalByScheme(List<Principal> list) {
        Map<String, List<String>> hashMap = new HashMap();
        for (Principal principal : list) {
            String provider = principal.getProvider();
            if (!hashMap.containsKey(provider)) {
                hashMap.put(provider, new ArrayList());
            }
            ((List) hashMap.get(provider)).add(principal.getId());
        }
        return hashMap;
    }

    private Map<String, ConditionsByKey> groupConditionsByTypeAndKey(List<Condition> list) {
        Map<String, ConditionsByKey> hashMap = new HashMap();
        for (Condition condition : list) {
            String type = condition.getType();
            String conditionKey = condition.getConditionKey();
            if (!hashMap.containsKey(type)) {
                hashMap.put(type, new ConditionsByKey());
            }
            ((ConditionsByKey) hashMap.get(type)).addValuesToKey(conditionKey, condition.getValues());
        }
        return hashMap;
    }

    private void writeJsonArray(String str, List<String> list) throws IOException {
        writeJsonArrayStart(str);
        for (String value : list) {
            this.jsonWriter.value(value);
        }
        writeJsonArrayEnd();
    }

    private void writeJsonObjectStart(String str) throws IOException {
        this.jsonWriter.name(str);
        this.jsonWriter.beginObject();
    }

    private void writeJsonObjectEnd() throws IOException {
        this.jsonWriter.endObject();
    }

    private void writeJsonArrayStart(String str) throws IOException {
        this.jsonWriter.name(str);
        this.jsonWriter.beginArray();
    }

    private void writeJsonArrayEnd() throws IOException {
        this.jsonWriter.endArray();
    }

    private void writeJsonKeyValue(String str, String str2) throws IOException {
        this.jsonWriter.name(str);
        this.jsonWriter.value(str2);
    }
}
