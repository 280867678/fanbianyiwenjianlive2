package com.facebook.stetho.inspector.protocol.module;

import android.content.Context;
import com.facebook.stetho.common.LogUtil;
import com.facebook.stetho.inspector.console.RuntimeRepl;
import com.facebook.stetho.inspector.console.RuntimeReplFactory;
import com.facebook.stetho.inspector.helper.ObjectIdMapper;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcException;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.jsonrpc.protocol.JsonRpcError;
import com.facebook.stetho.inspector.jsonrpc.protocol.JsonRpcError.ErrorCode;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import com.facebook.stetho.inspector.runtime.RhinoDetectingRuntimeReplFactory;
import com.facebook.stetho.json.ObjectMapper;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public class Runtime implements ChromeDevtoolsDomain {
    private static final Map<JsonRpcPeer, Session> sSessions = Collections.synchronizedMap(new HashMap());
    private final ObjectMapper mObjectMapper;
    private final RuntimeReplFactory mReplFactory;

    private static class Session {
        private final ObjectMapper mObjectMapper;
        private final ObjectIdMapper mObjects;
        @Nullable
        private RuntimeRepl mRepl;

        private Session() {
            this.mObjects = new ObjectIdMapper();
            this.mObjectMapper = new ObjectMapper();
        }

        public ObjectIdMapper getObjects() {
            return this.mObjects;
        }

        public Object getObjectOrThrow(String str) throws JsonRpcException {
            Object objectForId = getObjects().getObjectForId(Integer.parseInt(str));
            if (objectForId != null) {
                return objectForId;
            }
            ErrorCode errorCode = ErrorCode.INVALID_REQUEST;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("No object found for ");
            stringBuilder.append(str);
            throw new JsonRpcException(new JsonRpcError(errorCode, stringBuilder.toString(), null));
        }

        public Runtime$RemoteObject objectForRemote(Object obj) {
            Runtime$RemoteObject runtime$RemoteObject = new Runtime$RemoteObject();
            if (obj == null) {
                runtime$RemoteObject.type = Runtime$ObjectType.OBJECT;
                runtime$RemoteObject.subtype = Runtime$ObjectSubType.NULL;
                runtime$RemoteObject.value = JSONObject.NULL;
            } else if (obj instanceof Boolean) {
                runtime$RemoteObject.type = Runtime$ObjectType.BOOLEAN;
                runtime$RemoteObject.value = obj;
            } else if (obj instanceof Number) {
                runtime$RemoteObject.type = Runtime$ObjectType.NUMBER;
                runtime$RemoteObject.value = obj;
            } else if (obj instanceof Character) {
                runtime$RemoteObject.type = Runtime$ObjectType.NUMBER;
                runtime$RemoteObject.value = Integer.valueOf(((Character) obj).charValue());
            } else if (obj instanceof String) {
                runtime$RemoteObject.type = Runtime$ObjectType.STRING;
                runtime$RemoteObject.value = String.valueOf(obj);
            } else {
                runtime$RemoteObject.type = Runtime$ObjectType.OBJECT;
                runtime$RemoteObject.className = "What??";
                runtime$RemoteObject.objectId = String.valueOf(this.mObjects.putObject(obj));
                if (obj.getClass().isArray()) {
                    runtime$RemoteObject.description = "array";
                } else if (obj instanceof List) {
                    runtime$RemoteObject.description = "List";
                } else if (obj instanceof Set) {
                    runtime$RemoteObject.description = "Set";
                } else if (obj instanceof Map) {
                    runtime$RemoteObject.description = "Map";
                } else {
                    runtime$RemoteObject.description = Runtime.getPropertyClassName(obj);
                }
            }
            return runtime$RemoteObject;
        }

        public Runtime$EvaluateResponse evaluate(RuntimeReplFactory runtimeReplFactory, JSONObject jSONObject) {
            Runtime$EvaluateRequest runtime$EvaluateRequest = (Runtime$EvaluateRequest) this.mObjectMapper.convertValue(jSONObject, Runtime$EvaluateRequest.class);
            try {
                if (runtime$EvaluateRequest.objectGroup.equals("console")) {
                    return buildNormalResponse(getRepl(runtimeReplFactory).evaluate(runtime$EvaluateRequest.expression));
                }
                return buildExceptionResponse("Not supported by FAB");
            } catch (RuntimeReplFactory runtimeReplFactory2) {
                return buildExceptionResponse(runtimeReplFactory2);
            }
        }

        @Nonnull
        private synchronized RuntimeRepl getRepl(RuntimeReplFactory runtimeReplFactory) {
            if (this.mRepl == null) {
                this.mRepl = runtimeReplFactory.newInstance();
            }
            return this.mRepl;
        }

        private Runtime$EvaluateResponse buildNormalResponse(Object obj) {
            Runtime$EvaluateResponse runtime$EvaluateResponse = new Runtime$EvaluateResponse(null);
            runtime$EvaluateResponse.wasThrown = false;
            runtime$EvaluateResponse.result = objectForRemote(obj);
            return runtime$EvaluateResponse;
        }

        private Runtime$EvaluateResponse buildExceptionResponse(Object obj) {
            Runtime$EvaluateResponse runtime$EvaluateResponse = new Runtime$EvaluateResponse(null);
            runtime$EvaluateResponse.wasThrown = true;
            runtime$EvaluateResponse.result = objectForRemote(obj);
            runtime$EvaluateResponse.exceptionDetails = new Runtime$ExceptionDetails(null);
            runtime$EvaluateResponse.exceptionDetails.text = obj.toString();
            return runtime$EvaluateResponse;
        }

        public Runtime$GetPropertiesResponse getProperties(JSONObject jSONObject) throws JsonRpcException {
            Runtime$GetPropertiesRequest runtime$GetPropertiesRequest = (Runtime$GetPropertiesRequest) this.mObjectMapper.convertValue(jSONObject, Runtime$GetPropertiesRequest.class);
            if (runtime$GetPropertiesRequest.ownProperties) {
                jSONObject = getObjectOrThrow(runtime$GetPropertiesRequest.objectId);
                if (jSONObject.getClass().isArray()) {
                    jSONObject = arrayToList(jSONObject);
                }
                if (jSONObject instanceof Runtime$ObjectProtoContainer) {
                    return getPropertiesForProtoContainer((Runtime$ObjectProtoContainer) jSONObject);
                }
                if (jSONObject instanceof List) {
                    return getPropertiesForIterable((List) jSONObject, true);
                }
                if (jSONObject instanceof Set) {
                    return getPropertiesForIterable((Set) jSONObject, false);
                }
                if (jSONObject instanceof Map) {
                    return getPropertiesForMap(jSONObject);
                }
                return getPropertiesForObject(jSONObject);
            }
            jSONObject = new Runtime$GetPropertiesResponse(null);
            jSONObject.result = new ArrayList();
            return jSONObject;
        }

        private List<?> arrayToList(Object obj) {
            Class cls = obj.getClass();
            if (!cls.isArray()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Argument must be an array.  Was ");
                stringBuilder.append(cls);
                throw new IllegalArgumentException(stringBuilder.toString());
            } else if (!cls.getComponentType().isPrimitive()) {
                return Arrays.asList((Object[]) obj);
            } else {
                int length = Array.getLength(obj);
                List<?> arrayList = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    arrayList.add(Array.get(obj, i));
                }
                return arrayList;
            }
        }

        private Runtime$GetPropertiesResponse getPropertiesForProtoContainer(Runtime$ObjectProtoContainer runtime$ObjectProtoContainer) {
            runtime$ObjectProtoContainer = runtime$ObjectProtoContainer.object;
            Runtime$RemoteObject runtime$RemoteObject = new Runtime$RemoteObject();
            runtime$RemoteObject.type = Runtime$ObjectType.OBJECT;
            runtime$RemoteObject.subtype = Runtime$ObjectSubType.NODE;
            runtime$RemoteObject.className = runtime$ObjectProtoContainer.getClass().getName();
            runtime$RemoteObject.description = Runtime.getPropertyClassName(runtime$ObjectProtoContainer);
            runtime$RemoteObject.objectId = String.valueOf(this.mObjects.putObject(runtime$ObjectProtoContainer));
            runtime$ObjectProtoContainer = new Runtime$PropertyDescriptor(null);
            runtime$ObjectProtoContainer.name = "1";
            runtime$ObjectProtoContainer.value = runtime$RemoteObject;
            Runtime$GetPropertiesResponse runtime$GetPropertiesResponse = new Runtime$GetPropertiesResponse(null);
            runtime$GetPropertiesResponse.result = new ArrayList(1);
            runtime$GetPropertiesResponse.result.add(runtime$ObjectProtoContainer);
            return runtime$GetPropertiesResponse;
        }

        private Runtime$GetPropertiesResponse getPropertiesForIterable(Iterable<?> iterable, boolean z) {
            Runtime$GetPropertiesResponse runtime$GetPropertiesResponse = new Runtime$GetPropertiesResponse(null);
            List arrayList = new ArrayList();
            int i = 0;
            for (Object next : iterable) {
                int i2;
                String valueOf;
                Runtime$PropertyDescriptor runtime$PropertyDescriptor = new Runtime$PropertyDescriptor(null);
                if (z) {
                    i2 = i + 1;
                    valueOf = String.valueOf(i);
                } else {
                    i2 = i;
                    valueOf = null;
                }
                runtime$PropertyDescriptor.name = valueOf;
                runtime$PropertyDescriptor.value = objectForRemote(next);
                arrayList.add(runtime$PropertyDescriptor);
                i = i2;
            }
            runtime$GetPropertiesResponse.result = arrayList;
            return runtime$GetPropertiesResponse;
        }

        private Runtime$GetPropertiesResponse getPropertiesForMap(Object obj) {
            Runtime$GetPropertiesResponse runtime$GetPropertiesResponse = new Runtime$GetPropertiesResponse(null);
            List arrayList = new ArrayList();
            for (Entry entry : ((Map) obj).entrySet()) {
                Runtime$PropertyDescriptor runtime$PropertyDescriptor = new Runtime$PropertyDescriptor(null);
                runtime$PropertyDescriptor.name = String.valueOf(entry.getKey());
                runtime$PropertyDescriptor.value = objectForRemote(entry.getValue());
                arrayList.add(runtime$PropertyDescriptor);
            }
            runtime$GetPropertiesResponse.result = arrayList;
            return runtime$GetPropertiesResponse;
        }

        private Runtime$GetPropertiesResponse getPropertiesForObject(Object obj) {
            Runtime$GetPropertiesResponse runtime$GetPropertiesResponse = new Runtime$GetPropertiesResponse(null);
            List arrayList = new ArrayList();
            for (Class cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
                String str;
                List<Field> arrayList2 = new ArrayList(Arrays.asList(cls.getDeclaredFields()));
                Collections.reverse(arrayList2);
                if (cls == obj.getClass()) {
                    str = "";
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(cls.getSimpleName());
                    stringBuilder.append(".");
                    str = stringBuilder.toString();
                }
                for (Field field : arrayList2) {
                    if (!Modifier.isStatic(field.getModifiers())) {
                        field.setAccessible(true);
                        try {
                            Object obj2 = field.get(obj);
                            Runtime$PropertyDescriptor runtime$PropertyDescriptor = new Runtime$PropertyDescriptor(null);
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str);
                            stringBuilder2.append(field.getName());
                            runtime$PropertyDescriptor.name = stringBuilder2.toString();
                            runtime$PropertyDescriptor.value = objectForRemote(obj2);
                            arrayList.add(runtime$PropertyDescriptor);
                        } catch (Object obj3) {
                            throw new RuntimeException(obj3);
                        }
                    }
                }
            }
            Collections.reverse(arrayList);
            runtime$GetPropertiesResponse.result = arrayList;
            return runtime$GetPropertiesResponse;
        }
    }

    @Deprecated
    public Runtime() {
        this(new Runtime$1());
    }

    public Runtime(Context context) {
        this(new RhinoDetectingRuntimeReplFactory(context));
    }

    public Runtime(RuntimeReplFactory runtimeReplFactory) {
        this.mObjectMapper = new ObjectMapper();
        this.mReplFactory = runtimeReplFactory;
    }

    public static int mapObject(JsonRpcPeer jsonRpcPeer, Object obj) {
        return getSession(jsonRpcPeer).getObjects().putObject(obj);
    }

    @Nonnull
    private static synchronized Session getSession(JsonRpcPeer jsonRpcPeer) {
        Session session;
        synchronized (Runtime.class) {
            session = (Session) sSessions.get(jsonRpcPeer);
            if (session == null) {
                session = new Session();
                sSessions.put(jsonRpcPeer, session);
                jsonRpcPeer.registerDisconnectReceiver(new Runtime$2(jsonRpcPeer));
            }
        }
        return session;
    }

    public static void releaseObject(JsonRpcPeer jsonRpcPeer, Integer num) throws JSONException {
        getSession(jsonRpcPeer).getObjects().removeObjectById(num.intValue());
    }

    @ChromeDevtoolsMethod
    public void releaseObject(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) throws JSONException {
        getSession(jsonRpcPeer).getObjects().removeObjectById(Integer.parseInt(jSONObject.getString("objectId")));
    }

    @ChromeDevtoolsMethod
    public void releaseObjectGroup(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) {
        jsonRpcPeer = new StringBuilder();
        jsonRpcPeer.append("Ignoring request to releaseObjectGroup: ");
        jsonRpcPeer.append(jSONObject);
        LogUtil.w(jsonRpcPeer.toString());
    }

    @ChromeDevtoolsMethod
    public JsonRpcResult callFunctionOn(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) throws JsonRpcException {
        Runtime$CallFunctionOnRequest runtime$CallFunctionOnRequest = (Runtime$CallFunctionOnRequest) this.mObjectMapper.convertValue(jSONObject, Runtime$CallFunctionOnRequest.class);
        jsonRpcPeer = getSession(jsonRpcPeer);
        Object objectOrThrow = jsonRpcPeer.getObjectOrThrow(runtime$CallFunctionOnRequest.objectId);
        if (runtime$CallFunctionOnRequest.functionDeclaration.startsWith("function protoList(")) {
            jSONObject = new Runtime$ObjectProtoContainer(objectOrThrow);
            Runtime$RemoteObject runtime$RemoteObject = new Runtime$RemoteObject();
            runtime$RemoteObject.type = Runtime$ObjectType.OBJECT;
            runtime$RemoteObject.subtype = Runtime$ObjectSubType.NODE;
            runtime$RemoteObject.className = objectOrThrow.getClass().getName();
            runtime$RemoteObject.description = getPropertyClassName(objectOrThrow);
            runtime$RemoteObject.objectId = String.valueOf(jsonRpcPeer.getObjects().putObject(jSONObject));
            jsonRpcPeer = new Runtime$CallFunctionOnResponse(null);
            jsonRpcPeer.result = runtime$RemoteObject;
            jsonRpcPeer.wasThrown = Boolean.valueOf(null);
            return jsonRpcPeer;
        }
        ErrorCode errorCode = ErrorCode.INTERNAL_ERROR;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Expected protoList, got: ");
        stringBuilder.append(runtime$CallFunctionOnRequest.functionDeclaration);
        throw new JsonRpcException(new JsonRpcError(errorCode, stringBuilder.toString(), null));
    }

    @ChromeDevtoolsMethod
    public JsonRpcResult evaluate(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) {
        return getSession(jsonRpcPeer).evaluate(this.mReplFactory, jSONObject);
    }

    @ChromeDevtoolsMethod
    public JsonRpcResult getProperties(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) throws JsonRpcException {
        return getSession(jsonRpcPeer).getProperties(jSONObject);
    }

    private static String getPropertyClassName(Object obj) {
        String simpleName = obj.getClass().getSimpleName();
        return (simpleName == null || simpleName.length() == 0) ? obj.getClass().getName() : simpleName;
    }
}
