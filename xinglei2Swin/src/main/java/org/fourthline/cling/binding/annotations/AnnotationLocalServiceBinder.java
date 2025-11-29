package org.fourthline.cling.binding.annotations;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import org.fourthline.cling.binding.LocalServiceBinder;
import org.fourthline.cling.binding.LocalServiceBindingException;
import org.fourthline.cling.model.ValidationError;
import org.fourthline.cling.model.action.ActionExecutor;
import org.fourthline.cling.model.action.QueryStateVariableExecutor;
import org.fourthline.cling.model.meta.Action;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.meta.QueryStateVariableAction;
import org.fourthline.cling.model.meta.StateVariable;
import org.fourthline.cling.model.state.FieldStateVariableAccessor;
import org.fourthline.cling.model.state.GetterStateVariableAccessor;
import org.fourthline.cling.model.state.StateVariableAccessor;
import org.fourthline.cling.model.types.ServiceId;
import org.fourthline.cling.model.types.ServiceType;
import org.fourthline.cling.model.types.UDAServiceId;
import org.fourthline.cling.model.types.UDAServiceType;
import org.seamless.util.Reflections;

public class AnnotationLocalServiceBinder implements LocalServiceBinder {
    private static Logger log = Logger.getLogger(AnnotationLocalServiceBinder.class.getName());

    protected boolean isActionExcluded(Action action) {
        return false;
    }

    public LocalService read(Class<?> cls) throws LocalServiceBindingException {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Reading and binding annotations of service implementation class: ");
        stringBuilder.append(cls);
        logger.fine(stringBuilder.toString());
        if (cls.isAnnotationPresent(UpnpService.class)) {
            ServiceId uDAServiceId;
            ServiceType uDAServiceType;
            UpnpService upnpService = (UpnpService) cls.getAnnotation(UpnpService.class);
            UpnpServiceId serviceId = upnpService.serviceId();
            UpnpServiceType serviceType = upnpService.serviceType();
            if (serviceId.namespace().equals(UDAServiceId.DEFAULT_NAMESPACE)) {
                uDAServiceId = new UDAServiceId(serviceId.value());
            } else {
                uDAServiceId = new ServiceId(serviceId.namespace(), serviceId.value());
            }
            ServiceId serviceId2 = uDAServiceId;
            if (serviceType.namespace().equals("schemas-upnp-org")) {
                uDAServiceType = new UDAServiceType(serviceType.value(), serviceType.version());
            } else {
                uDAServiceType = new ServiceType(serviceType.namespace(), serviceType.value(), serviceType.version());
            }
            return read((Class) cls, serviceId2, uDAServiceType, upnpService.supportsQueryStateVariables(), readStringConvertibleTypes(upnpService.stringConvertibleTypes()));
        }
        throw new LocalServiceBindingException("Given class is not an @UpnpService");
    }

    public LocalService read(Class<?> cls, ServiceId serviceId, ServiceType serviceType, boolean z, Class[] clsArr) throws LocalServiceBindingException {
        return read((Class) cls, serviceId, serviceType, z, new HashSet(Arrays.asList(clsArr)));
    }

    public LocalService read(Class<?> cls, ServiceId serviceId, ServiceType serviceType, boolean z, Set<Class> set) throws LocalServiceBindingException {
        Map readStateVariables = readStateVariables(cls, set);
        Map readActions = readActions(cls, readStateVariables, set);
        if (z) {
            readActions.put(new QueryStateVariableAction(), new QueryStateVariableExecutor());
        }
        try {
            return new LocalService(serviceType, serviceId, readActions, readStateVariables, set, z);
        } catch (Class<?> cls2) {
            serviceId = log;
            serviceType = new StringBuilder();
            serviceType.append("Could not validate device model: ");
            serviceType.append(cls2.toString());
            serviceId.severe(serviceType.toString());
            cls2 = cls2.getErrors().iterator();
            while (cls2.hasNext() != null) {
                log.severe(((ValidationError) cls2.next()).toString());
            }
            throw new LocalServiceBindingException("Validation of model failed, check the log");
        }
    }

    protected java.util.Set<java.lang.Class> readStringConvertibleTypes(java.lang.Class[] r7) throws org.fourthline.cling.binding.LocalServiceBindingException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = r7.length;
        r1 = 0;
        r2 = 0;
    L_0x0003:
        if (r2 >= r0) goto L_0x004c;
    L_0x0005:
        r3 = r7[r2];
        r4 = r3.getModifiers();
        r4 = java.lang.reflect.Modifier.isPublic(r4);
        if (r4 == 0) goto L_0x0035;
    L_0x0011:
        r4 = 1;
        r4 = new java.lang.Class[r4];	 Catch:{ NoSuchMethodException -> 0x001e }
        r5 = java.lang.String.class;	 Catch:{ NoSuchMethodException -> 0x001e }
        r4[r1] = r5;	 Catch:{ NoSuchMethodException -> 0x001e }
        r3.getConstructor(r4);	 Catch:{ NoSuchMethodException -> 0x001e }
        r2 = r2 + 1;
        goto L_0x0003;
    L_0x001e:
        r7 = new org.fourthline.cling.binding.LocalServiceBindingException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Declared string-convertible type needs a public single-argument String constructor: ";
        r0.append(r1);
        r0.append(r3);
        r0 = r0.toString();
        r7.<init>(r0);
        throw r7;
    L_0x0035:
        r7 = new org.fourthline.cling.binding.LocalServiceBindingException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Declared string-convertible type must be public: ";
        r0.append(r1);
        r0.append(r3);
        r0 = r0.toString();
        r7.<init>(r0);
        throw r7;
    L_0x004c:
        r0 = new java.util.HashSet;
        r7 = java.util.Arrays.asList(r7);
        r0.<init>(r7);
        r7 = java.net.URI.class;
        r0.add(r7);
        r7 = java.net.URL.class;
        r0.add(r7);
        r7 = org.fourthline.cling.model.types.csv.CSV.class;
        r0.add(r7);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.binding.annotations.AnnotationLocalServiceBinder.readStringConvertibleTypes(java.lang.Class[]):java.util.Set<java.lang.Class>");
    }

    protected Map<StateVariable, StateVariableAccessor> readStateVariables(Class<?> cls, Set<Class> set) throws LocalServiceBindingException {
        Map<StateVariable, StateVariableAccessor> hashMap = new HashMap();
        if (cls.isAnnotationPresent(UpnpStateVariables.class)) {
            UpnpStateVariables upnpStateVariables = (UpnpStateVariables) cls.getAnnotation(UpnpStateVariables.class);
            UpnpStateVariable[] value = upnpStateVariables.value();
            int length = value.length;
            int i = 0;
            while (i < length) {
                UpnpStateVariable upnpStateVariable = value[i];
                if (upnpStateVariable.name().length() != 0) {
                    String toJavaStateVariableName = toJavaStateVariableName(upnpStateVariable.name());
                    Method getterMethod = Reflections.getGetterMethod(cls, toJavaStateVariableName);
                    Field field = Reflections.getField(cls, toJavaStateVariableName);
                    StateVariableAccessor stateVariableAccessor = null;
                    if (getterMethod != null && field != null) {
                        stateVariableAccessor = upnpStateVariables.preferFields() ? new FieldStateVariableAccessor(field) : new GetterStateVariableAccessor(getterMethod);
                    } else if (field != null) {
                        stateVariableAccessor = new FieldStateVariableAccessor(field);
                    } else if (getterMethod != null) {
                        stateVariableAccessor = new GetterStateVariableAccessor(getterMethod);
                    } else {
                        Logger logger = log;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("No field or getter found for state variable, skipping accessor: ");
                        stringBuilder.append(upnpStateVariable.name());
                        logger.finer(stringBuilder.toString());
                    }
                    hashMap.put(new AnnotationStateVariableBinder(upnpStateVariable, upnpStateVariable.name(), stateVariableAccessor, set).createStateVariable(), stateVariableAccessor);
                    i++;
                } else {
                    throw new LocalServiceBindingException("Class-level @UpnpStateVariable name attribute value required");
                }
            }
        }
        for (Field field2 : Reflections.getFields(cls, UpnpStateVariable.class)) {
            String toUpnpStateVariableName;
            UpnpStateVariable upnpStateVariable2 = (UpnpStateVariable) field2.getAnnotation(UpnpStateVariable.class);
            StateVariableAccessor fieldStateVariableAccessor = new FieldStateVariableAccessor(field2);
            if (upnpStateVariable2.name().length() == 0) {
                toUpnpStateVariableName = toUpnpStateVariableName(field2.getName());
            } else {
                toUpnpStateVariableName = upnpStateVariable2.name();
            }
            hashMap.put(new AnnotationStateVariableBinder(upnpStateVariable2, toUpnpStateVariableName, fieldStateVariableAccessor, set).createStateVariable(), fieldStateVariableAccessor);
        }
        cls = Reflections.getMethods(cls, UpnpStateVariable.class).iterator();
        while (cls.hasNext()) {
            Method method = (Method) cls.next();
            toUpnpStateVariableName = Reflections.getMethodPropertyName(method.getName());
            if (toUpnpStateVariableName == null) {
                set = new StringBuilder();
                set.append("Annotated method is not a getter method (: ");
                set.append(method);
                throw new LocalServiceBindingException(set.toString());
            } else if (method.getParameterTypes().length <= 0) {
                upnpStateVariable2 = (UpnpStateVariable) method.getAnnotation(UpnpStateVariable.class);
                fieldStateVariableAccessor = new GetterStateVariableAccessor(method);
                if (upnpStateVariable2.name().length() == 0) {
                    toUpnpStateVariableName = toUpnpStateVariableName(toUpnpStateVariableName);
                } else {
                    toUpnpStateVariableName = upnpStateVariable2.name();
                }
                hashMap.put(new AnnotationStateVariableBinder(upnpStateVariable2, toUpnpStateVariableName, fieldStateVariableAccessor, set).createStateVariable(), fieldStateVariableAccessor);
            } else {
                set = new StringBuilder();
                set.append("Getter method defined as @UpnpStateVariable can not have parameters: ");
                set.append(method);
                throw new LocalServiceBindingException(set.toString());
            }
        }
        return hashMap;
    }

    protected Map<Action, ActionExecutor> readActions(Class<?> cls, Map<StateVariable, StateVariableAccessor> map, Set<Class> set) throws LocalServiceBindingException {
        Map<Action, ActionExecutor> hashMap = new HashMap();
        cls = Reflections.getMethods(cls, UpnpAction.class).iterator();
        while (cls.hasNext()) {
            Action appendAction = new AnnotationActionBinder((Method) cls.next(), map, set).appendAction(hashMap);
            if (isActionExcluded(appendAction)) {
                hashMap.remove(appendAction);
            }
        }
        return hashMap;
    }

    static String toUpnpStateVariableName(String str) {
        if (str.length() >= 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str.substring(0, 1).toUpperCase(Locale.ROOT));
            stringBuilder.append(str.substring(1));
            return stringBuilder.toString();
        }
        throw new IllegalArgumentException("Variable name must be at least 1 character long");
    }

    static String toJavaStateVariableName(String str) {
        if (str.length() >= 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str.substring(0, 1).toLowerCase(Locale.ROOT));
            stringBuilder.append(str.substring(1));
            return stringBuilder.toString();
        }
        throw new IllegalArgumentException("Variable name must be at least 1 character long");
    }

    static String toUpnpActionName(String str) {
        if (str.length() >= 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str.substring(0, 1).toUpperCase(Locale.ROOT));
            stringBuilder.append(str.substring(1));
            return stringBuilder.toString();
        }
        throw new IllegalArgumentException("Action name must be at least 1 character long");
    }

    static String toJavaActionName(String str) {
        if (str.length() >= 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str.substring(0, 1).toLowerCase(Locale.ROOT));
            stringBuilder.append(str.substring(1));
            return stringBuilder.toString();
        }
        throw new IllegalArgumentException("Variable name must be at least 1 character long");
    }
}
