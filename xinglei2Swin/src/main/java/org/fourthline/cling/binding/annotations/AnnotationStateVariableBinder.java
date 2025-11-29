package org.fourthline.cling.binding.annotations;

import java.util.Set;
import java.util.logging.Logger;
import org.fourthline.cling.binding.AllowedValueProvider;
import org.fourthline.cling.binding.AllowedValueRangeProvider;
import org.fourthline.cling.binding.LocalServiceBindingException;
import org.fourthline.cling.model.ModelUtil;
import org.fourthline.cling.model.meta.StateVariableAllowedValueRange;
import org.fourthline.cling.model.state.StateVariableAccessor;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.model.types.Datatype.Builtin;
import org.fourthline.cling.model.types.Datatype.Default;

public class AnnotationStateVariableBinder {
    private static Logger log = Logger.getLogger(AnnotationLocalServiceBinder.class.getName());
    protected StateVariableAccessor accessor;
    protected UpnpStateVariable annotation;
    protected String name;
    protected Set<Class> stringConvertibleTypes;

    public AnnotationStateVariableBinder(UpnpStateVariable upnpStateVariable, String str, StateVariableAccessor stateVariableAccessor, Set<Class> set) {
        this.annotation = upnpStateVariable;
        this.name = str;
        this.accessor = stateVariableAccessor;
        this.stringConvertibleTypes = set;
    }

    public UpnpStateVariable getAnnotation() {
        return this.annotation;
    }

    public String getName() {
        return this.name;
    }

    public StateVariableAccessor getAccessor() {
        return this.accessor;
    }

    public Set<Class> getStringConvertibleTypes() {
        return this.stringConvertibleTypes;
    }

    protected org.fourthline.cling.model.meta.StateVariable createStateVariable() throws org.fourthline.cling.binding.LocalServiceBindingException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r13 = this;
        r0 = log;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Creating state variable '";
        r1.append(r2);
        r2 = r13.getName();
        r1.append(r2);
        r2 = "' with accessor: ";
        r1.append(r2);
        r2 = r13.getAccessor();
        r1.append(r2);
        r1 = r1.toString();
        r0.fine(r1);
        r0 = r13.createDatatype();
        r1 = r13.createDefaultValue(r0);
        r2 = org.fourthline.cling.model.types.Datatype.Builtin.STRING;
        r3 = r0.getBuiltin();
        r2 = r2.equals(r3);
        r3 = 0;
        r4 = "Default value '";
        r5 = 0;
        if (r2 == 0) goto L_0x00f2;
    L_0x003e:
        r2 = r13.getAnnotation();
        r2 = r2.allowedValueProvider();
        r6 = java.lang.Void.TYPE;
        if (r2 == r6) goto L_0x004f;
    L_0x004a:
        r2 = r13.getAllowedValuesFromProvider();
        goto L_0x00b8;
    L_0x004f:
        r2 = r13.getAnnotation();
        r2 = r2.allowedValues();
        r2 = r2.length;
        if (r2 <= 0) goto L_0x0063;
    L_0x005a:
        r2 = r13.getAnnotation();
        r2 = r2.allowedValues();
        goto L_0x00b8;
    L_0x0063:
        r2 = r13.getAnnotation();
        r2 = r2.allowedValuesEnum();
        r6 = java.lang.Void.TYPE;
        if (r2 == r6) goto L_0x007c;
    L_0x006f:
        r2 = r13.getAnnotation();
        r2 = r2.allowedValuesEnum();
        r2 = r13.getAllowedValues(r2);
        goto L_0x00b8;
    L_0x007c:
        r2 = r13.getAccessor();
        if (r2 == 0) goto L_0x009d;
    L_0x0082:
        r2 = r13.getAccessor();
        r2 = r2.getReturnType();
        r2 = r2.isEnum();
        if (r2 == 0) goto L_0x009d;
    L_0x0090:
        r2 = r13.getAccessor();
        r2 = r2.getReturnType();
        r2 = r13.getAllowedValues(r2);
        goto L_0x00b8;
    L_0x009d:
        r2 = log;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r7 = "Not restricting allowed values (of string typed state var): ";
        r6.append(r7);
        r7 = r13.getName();
        r6.append(r7);
        r6 = r6.toString();
        r2.finer(r6);
        r2 = r3;
    L_0x00b8:
        if (r2 == 0) goto L_0x00f3;
    L_0x00ba:
        if (r1 == 0) goto L_0x00f3;
    L_0x00bc:
        r6 = r2.length;
        r7 = 0;
    L_0x00be:
        if (r7 >= r6) goto L_0x00cd;
    L_0x00c0:
        r8 = r2[r7];
        r8 = r8.equals(r1);
        if (r8 == 0) goto L_0x00ca;
    L_0x00c8:
        r6 = 1;
        goto L_0x00ce;
    L_0x00ca:
        r7 = r7 + 1;
        goto L_0x00be;
    L_0x00cd:
        r6 = 0;
    L_0x00ce:
        if (r6 == 0) goto L_0x00d1;
    L_0x00d0:
        goto L_0x00f3;
    L_0x00d1:
        r0 = new org.fourthline.cling.binding.LocalServiceBindingException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r2.append(r4);
        r2.append(r1);
        r1 = "' is not in allowed values of: ";
        r2.append(r1);
        r1 = r13.getName();
        r2.append(r1);
        r1 = r2.toString();
        r0.<init>(r1);
        throw r0;
    L_0x00f2:
        r2 = r3;
    L_0x00f3:
        r6 = r0.getBuiltin();
        r6 = org.fourthline.cling.model.types.Datatype.Builtin.isNumeric(r6);
        if (r6 == 0) goto L_0x01b6;
    L_0x00fd:
        r6 = r13.getAnnotation();
        r6 = r6.allowedValueRangeProvider();
        r7 = java.lang.Void.TYPE;
        if (r6 == r7) goto L_0x010e;
    L_0x0109:
        r3 = r13.getAllowedRangeFromProvider();
        goto L_0x0161;
    L_0x010e:
        r6 = r13.getAnnotation();
        r6 = r6.allowedValueMinimum();
        r8 = 0;
        r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1));
        if (r10 > 0) goto L_0x0144;
    L_0x011c:
        r6 = r13.getAnnotation();
        r6 = r6.allowedValueMaximum();
        r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1));
        if (r10 <= 0) goto L_0x0129;
    L_0x0128:
        goto L_0x0144;
    L_0x0129:
        r6 = log;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r8 = "Not restricting allowed value range (of numeric typed state var): ";
        r7.append(r8);
        r8 = r13.getName();
        r7.append(r8);
        r7 = r7.toString();
        r6.finer(r7);
        goto L_0x0161;
    L_0x0144:
        r3 = r13.getAnnotation();
        r7 = r3.allowedValueMinimum();
        r3 = r13.getAnnotation();
        r9 = r3.allowedValueMaximum();
        r3 = r13.getAnnotation();
        r11 = r3.allowedValueStep();
        r6 = r13;
        r3 = r6.getAllowedValueRange(r7, r9, r11);
    L_0x0161:
        if (r1 == 0) goto L_0x01b6;
    L_0x0163:
        if (r3 == 0) goto L_0x01b6;
    L_0x0165:
        r6 = java.lang.Long.valueOf(r1);	 Catch:{ Exception -> 0x0195 }
        r6 = r6.longValue();	 Catch:{ Exception -> 0x0195 }
        r6 = r3.isInRange(r6);
        if (r6 == 0) goto L_0x0174;
    L_0x0173:
        goto L_0x01b6;
    L_0x0174:
        r0 = new org.fourthline.cling.binding.LocalServiceBindingException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r2.append(r4);
        r2.append(r1);
        r1 = "' is not in allowed range of: ";
        r2.append(r1);
        r1 = r13.getName();
        r2.append(r1);
        r1 = r2.toString();
        r0.<init>(r1);
        throw r0;
    L_0x0195:
        r0 = new org.fourthline.cling.binding.LocalServiceBindingException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r2.append(r4);
        r2.append(r1);
        r1 = "' is not numeric (for range checking) of: ";
        r2.append(r1);
        r1 = r13.getName();
        r2.append(r1);
        r1 = r2.toString();
        r0.<init>(r1);
        throw r0;
    L_0x01b6:
        r4 = r13.getAnnotation();
        r4 = r4.sendEvents();
        if (r4 == 0) goto L_0x01e2;
    L_0x01c0:
        r6 = r13.getAccessor();
        if (r6 == 0) goto L_0x01c7;
    L_0x01c6:
        goto L_0x01e2;
    L_0x01c7:
        r0 = new org.fourthline.cling.binding.LocalServiceBindingException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "State variable sends events but has no accessor for field or getter: ";
        r1.append(r2);
        r2 = r13.getName();
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1);
        throw r0;
    L_0x01e2:
        if (r4 == 0) goto L_0x0251;
    L_0x01e4:
        r6 = r13.getAnnotation();
        r6 = r6.eventMaximumRateMilliseconds();
        if (r6 <= 0) goto L_0x0215;
    L_0x01ee:
        r6 = log;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r8 = "Moderating state variable events using maximum rate (milliseconds): ";
        r7.append(r8);
        r8 = r13.getAnnotation();
        r8 = r8.eventMaximumRateMilliseconds();
        r7.append(r8);
        r7 = r7.toString();
        r6.finer(r7);
        r6 = r13.getAnnotation();
        r6 = r6.eventMaximumRateMilliseconds();
        goto L_0x0216;
    L_0x0215:
        r6 = 0;
    L_0x0216:
        r7 = r13.getAnnotation();
        r7 = r7.eventMinimumDelta();
        if (r7 <= 0) goto L_0x0252;
    L_0x0220:
        r7 = r0.getBuiltin();
        r7 = org.fourthline.cling.model.types.Datatype.Builtin.isNumeric(r7);
        if (r7 == 0) goto L_0x0252;
    L_0x022a:
        r5 = log;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r8 = "Moderating state variable events using minimum delta: ";
        r7.append(r8);
        r8 = r13.getAnnotation();
        r8 = r8.eventMinimumDelta();
        r7.append(r8);
        r7 = r7.toString();
        r5.finer(r7);
        r5 = r13.getAnnotation();
        r5 = r5.eventMinimumDelta();
        goto L_0x0252;
    L_0x0251:
        r6 = 0;
    L_0x0252:
        r7 = new org.fourthline.cling.model.meta.StateVariableTypeDetails;
        r7.<init>(r0, r1, r2, r3);
        r0 = new org.fourthline.cling.model.meta.StateVariableEventDetails;
        r0.<init>(r4, r6, r5);
        r1 = new org.fourthline.cling.model.meta.StateVariable;
        r2 = r13.getName();
        r1.<init>(r2, r7, r0);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.binding.annotations.AnnotationStateVariableBinder.createStateVariable():org.fourthline.cling.model.meta.StateVariable");
    }

    protected Datatype createDatatype() throws LocalServiceBindingException {
        String datatype = getAnnotation().datatype();
        if (datatype.length() == 0 && getAccessor() != null) {
            Class returnType = getAccessor().getReturnType();
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Using accessor return type as state variable type: ");
            stringBuilder.append(returnType);
            logger.finer(stringBuilder.toString());
            if (ModelUtil.isStringConvertibleType(getStringConvertibleTypes(), returnType)) {
                log.finer("Return type is string-convertible, using string datatype");
                return Default.STRING.getBuiltinType().getDatatype();
            }
            Default byJavaType = Default.getByJavaType(returnType);
            if (byJavaType != null) {
                Logger logger2 = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Return type has default UPnP datatype: ");
                stringBuilder2.append(byJavaType);
                logger2.finer(stringBuilder2.toString());
                return byJavaType.getBuiltinType().getDatatype();
            }
        }
        if ((datatype == null || datatype.length() == 0) && (getAnnotation().allowedValues().length > 0 || getAnnotation().allowedValuesEnum() != Void.TYPE)) {
            log.finer("State variable has restricted allowed values, hence using 'string' datatype");
            datatype = "string";
        }
        if (datatype == null || datatype.length() == 0) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Could not detect datatype of state variable: ");
            stringBuilder3.append(getName());
            throw new LocalServiceBindingException(stringBuilder3.toString());
        }
        Logger logger3 = log;
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Trying to find built-in UPnP datatype for detected name: ");
        stringBuilder2.append(datatype);
        logger3.finer(stringBuilder2.toString());
        Builtin byDescriptorName = Builtin.getByDescriptorName(datatype);
        if (byDescriptorName != null) {
            logger3 = log;
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Found built-in UPnP datatype: ");
            stringBuilder2.append(byDescriptorName);
            logger3.finer(stringBuilder2.toString());
            return byDescriptorName.getDatatype();
        }
        throw new LocalServiceBindingException("No built-in UPnP datatype found, using CustomDataType (TODO: NOT IMPLEMENTED)");
    }

    protected String createDefaultValue(Datatype datatype) throws LocalServiceBindingException {
        if (getAnnotation().defaultValue().length() == 0) {
            return null;
        }
        try {
            datatype.valueOf(getAnnotation().defaultValue());
            datatype = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Found state variable default value: ");
            stringBuilder.append(getAnnotation().defaultValue());
            datatype.finer(stringBuilder.toString());
            return getAnnotation().defaultValue();
        } catch (Datatype datatype2) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Default value doesn't match datatype of state variable '");
            stringBuilder2.append(getName());
            stringBuilder2.append("': ");
            stringBuilder2.append(datatype2.getMessage());
            throw new LocalServiceBindingException(stringBuilder2.toString());
        }
    }

    protected String[] getAllowedValues(Class cls) throws LocalServiceBindingException {
        if (cls.isEnum()) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Restricting allowed values of state variable to Enum: ");
            stringBuilder.append(getName());
            logger.finer(stringBuilder.toString());
            String[] strArr = new String[cls.getEnumConstants().length];
            int i = 0;
            while (i < cls.getEnumConstants().length) {
                Object obj = cls.getEnumConstants()[i];
                if (obj.toString().length() <= 32) {
                    Logger logger2 = log;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Adding allowed value (converted to string): ");
                    stringBuilder2.append(obj.toString());
                    logger2.finer(stringBuilder2.toString());
                    strArr[i] = obj.toString();
                    i++;
                } else {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Allowed value string (that is, Enum constant name) is longer than 32 characters: ");
                    stringBuilder3.append(obj.toString());
                    throw new LocalServiceBindingException(stringBuilder3.toString());
                }
            }
            return strArr;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Allowed values type is not an Enum: ");
        stringBuilder.append(cls);
        throw new LocalServiceBindingException(stringBuilder.toString());
    }

    protected StateVariableAllowedValueRange getAllowedValueRange(long j, long j2, long j3) throws LocalServiceBindingException {
        if (j2 >= j) {
            return new StateVariableAllowedValueRange(j, j2, j3);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Allowed value range maximum is smaller than minimum: ");
        stringBuilder.append(getName());
        throw new LocalServiceBindingException(stringBuilder.toString());
    }

    protected String[] getAllowedValuesFromProvider() throws LocalServiceBindingException {
        Class cls = AllowedValueProvider.class;
        Class allowedValueProvider = getAnnotation().allowedValueProvider();
        if (cls.isAssignableFrom(allowedValueProvider)) {
            try {
                return ((AllowedValueProvider) allowedValueProvider.newInstance()).getValues();
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Allowed value provider can't be instantiated: ");
                stringBuilder.append(getName());
                throw new LocalServiceBindingException(stringBuilder.toString(), e);
            }
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Allowed value provider is not of type ");
        stringBuilder.append(cls);
        stringBuilder.append(": ");
        stringBuilder.append(getName());
        throw new LocalServiceBindingException(stringBuilder.toString());
    }

    protected StateVariableAllowedValueRange getAllowedRangeFromProvider() throws LocalServiceBindingException {
        Class cls = AllowedValueRangeProvider.class;
        Class allowedValueRangeProvider = getAnnotation().allowedValueRangeProvider();
        if (cls.isAssignableFrom(allowedValueRangeProvider)) {
            try {
                AllowedValueRangeProvider allowedValueRangeProvider2 = (AllowedValueRangeProvider) allowedValueRangeProvider.newInstance();
                return getAllowedValueRange(allowedValueRangeProvider2.getMinimum(), allowedValueRangeProvider2.getMaximum(), allowedValueRangeProvider2.getStep());
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Allowed value range provider can't be instantiated: ");
                stringBuilder.append(getName());
                throw new LocalServiceBindingException(stringBuilder.toString(), e);
            }
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Allowed value range provider is not of type ");
        stringBuilder.append(cls);
        stringBuilder.append(": ");
        stringBuilder.append(getName());
        throw new LocalServiceBindingException(stringBuilder.toString());
    }
}
