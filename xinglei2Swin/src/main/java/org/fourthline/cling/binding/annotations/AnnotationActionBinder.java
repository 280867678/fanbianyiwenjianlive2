package org.fourthline.cling.binding.annotations;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import org.fourthline.cling.binding.LocalServiceBindingException;
import org.fourthline.cling.model.Constants;
import org.fourthline.cling.model.ModelUtil;
import org.fourthline.cling.model.action.ActionExecutor;
import org.fourthline.cling.model.action.MethodActionExecutor;
import org.fourthline.cling.model.meta.Action;
import org.fourthline.cling.model.meta.ActionArgument;
import org.fourthline.cling.model.meta.ActionArgument.Direction;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.meta.StateVariable;
import org.fourthline.cling.model.profile.RemoteClientInfo;
import org.fourthline.cling.model.state.GetterStateVariableAccessor;
import org.fourthline.cling.model.state.StateVariableAccessor;
import org.fourthline.cling.model.types.Datatype.Default;
import org.seamless.util.Reflections;

public class AnnotationActionBinder {
    private static Logger log = Logger.getLogger(AnnotationLocalServiceBinder.class.getName());
    protected UpnpAction annotation;
    protected Method method;
    protected Map<StateVariable, StateVariableAccessor> stateVariables;
    protected Set<Class> stringConvertibleTypes;

    public AnnotationActionBinder(Method method, Map<StateVariable, StateVariableAccessor> map, Set<Class> set) {
        this.annotation = (UpnpAction) method.getAnnotation(UpnpAction.class);
        this.stateVariables = map;
        this.method = method;
        this.stringConvertibleTypes = set;
    }

    public UpnpAction getAnnotation() {
        return this.annotation;
    }

    public Map<StateVariable, StateVariableAccessor> getStateVariables() {
        return this.stateVariables;
    }

    public Method getMethod() {
        return this.method;
    }

    public Set<Class> getStringConvertibleTypes() {
        return this.stringConvertibleTypes;
    }

    public Action appendAction(Map<Action, ActionExecutor> map) throws LocalServiceBindingException {
        String name;
        if (getAnnotation().name().length() != 0) {
            name = getAnnotation().name();
        } else {
            name = AnnotationLocalServiceBinder.toUpnpActionName(getMethod().getName());
        }
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Creating action and executor: ");
        stringBuilder.append(name);
        logger.fine(stringBuilder.toString());
        List createInputArguments = createInputArguments();
        Map createOutputArguments = createOutputArguments();
        createInputArguments.addAll(createOutputArguments.keySet());
        Action action = new Action(name, (ActionArgument[]) createInputArguments.toArray(new ActionArgument[createInputArguments.size()]));
        map.put(action, createExecutor(createOutputArguments));
        return action;
    }

    protected ActionExecutor createExecutor(Map<ActionArgument<LocalService>, StateVariableAccessor> map) {
        return new MethodActionExecutor(map, getMethod());
    }

    protected List<ActionArgument> createInputArguments() throws LocalServiceBindingException {
        List<ActionArgument> arrayList = new ArrayList();
        Annotation[][] parameterAnnotations = getMethod().getParameterAnnotations();
        int i = 0;
        int i2 = 0;
        while (i < parameterAnnotations.length) {
            int i3 = i2;
            for (Annotation annotation : parameterAnnotations[i]) {
                if (annotation instanceof UpnpInputArgument) {
                    UpnpInputArgument upnpInputArgument = (UpnpInputArgument) annotation;
                    i3++;
                    String name = upnpInputArgument.name();
                    StateVariable findRelatedStateVariable = findRelatedStateVariable(upnpInputArgument.stateVariable(), name, getMethod().getName());
                    if (findRelatedStateVariable != null) {
                        validateType(findRelatedStateVariable, getMethod().getParameterTypes()[i]);
                        arrayList.add(new ActionArgument(name, upnpInputArgument.aliases(), findRelatedStateVariable.getName(), Direction.IN));
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Could not detected related state variable of argument: ");
                        stringBuilder.append(name);
                        throw new LocalServiceBindingException(stringBuilder.toString());
                    }
                }
            }
            i++;
            i2 = i3;
        }
        if (i2 < getMethod().getParameterTypes().length) {
            if (!RemoteClientInfo.class.isAssignableFrom(this.method.getParameterTypes()[this.method.getParameterTypes().length - 1])) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Method has parameters that are not input arguments: ");
                stringBuilder.append(getMethod().getName());
                throw new LocalServiceBindingException(stringBuilder.toString());
            }
        }
        return arrayList;
    }

    protected Map<ActionArgument<LocalService>, StateVariableAccessor> createOutputArguments() throws LocalServiceBindingException {
        Map<ActionArgument<LocalService>, StateVariableAccessor> linkedHashMap = new LinkedHashMap();
        UpnpAction upnpAction = (UpnpAction) getMethod().getAnnotation(UpnpAction.class);
        if (upnpAction.out().length == 0) {
            return linkedHashMap;
        }
        int i = 0;
        boolean z = true;
        if (upnpAction.out().length <= 1) {
            z = false;
        }
        UpnpOutputArgument[] out = upnpAction.out();
        int length = out.length;
        while (i < length) {
            UpnpOutputArgument upnpOutputArgument = out[i];
            String name = upnpOutputArgument.name();
            StateVariable findRelatedStateVariable = findRelatedStateVariable(upnpOutputArgument.stateVariable(), name, getMethod().getName());
            if (findRelatedStateVariable == null && upnpOutputArgument.getterName().length() > 0) {
                findRelatedStateVariable = findRelatedStateVariable(null, null, upnpOutputArgument.getterName());
            }
            if (findRelatedStateVariable != null) {
                StateVariableAccessor findOutputArgumentAccessor = findOutputArgumentAccessor(findRelatedStateVariable, upnpOutputArgument.getterName(), z);
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Found related state variable for output argument '");
                stringBuilder.append(name);
                stringBuilder.append("': ");
                stringBuilder.append(findRelatedStateVariable);
                logger.finer(stringBuilder.toString());
                linkedHashMap.put(new ActionArgument(name, findRelatedStateVariable.getName(), Direction.OUT, z ^ 1), findOutputArgumentAccessor);
                i++;
            } else {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Related state variable not found for output argument: ");
                stringBuilder2.append(name);
                throw new LocalServiceBindingException(stringBuilder2.toString());
            }
        }
        return linkedHashMap;
    }

    protected StateVariableAccessor findOutputArgumentAccessor(StateVariable stateVariable, String str, boolean z) throws LocalServiceBindingException {
        String str2 = "Declared getter method '";
        StringBuilder stringBuilder;
        if (getMethod().getReturnType().equals(Void.TYPE)) {
            if (str == null || str.length() > false) {
                str = log;
                z = new StringBuilder();
                z.append("Action method is void, trying to find existing accessor of related: ");
                z.append(stateVariable);
                str.finer(z.toString());
                return (StateVariableAccessor) getStateVariables().get(stateVariable);
            }
            z = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Action method is void, will use getter method named: ");
            stringBuilder.append(str);
            z.finer(stringBuilder.toString());
            z = Reflections.getMethod(getMethod().getDeclaringClass(), str);
            if (z) {
                validateType(stateVariable, z.getReturnType());
                return new GetterStateVariableAccessor(z);
            }
            z = new StringBuilder();
            z.append(str2);
            z.append(str);
            z.append("' not found on: ");
            z.append(getMethod().getDeclaringClass());
            throw new LocalServiceBindingException(z.toString());
        } else if (str == null || str.length() <= 0) {
            if (!z) {
                str = log;
                z = new StringBuilder();
                z.append("Action method is not void, will use the returned instance: ");
                z.append(getMethod().getReturnType());
                str.finer(z.toString());
                validateType(stateVariable, getMethod().getReturnType());
            }
            return null;
        } else {
            z = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Action method is not void, will use getter method on returned instance: ");
            stringBuilder.append(str);
            z.finer(stringBuilder.toString());
            z = Reflections.getMethod(getMethod().getReturnType(), str);
            if (z) {
                validateType(stateVariable, z.getReturnType());
                return new GetterStateVariableAccessor(z);
            }
            z = new StringBuilder();
            z.append(str2);
            z.append(str);
            z.append("' not found on return type: ");
            z.append(getMethod().getReturnType());
            throw new LocalServiceBindingException(z.toString());
        }
    }

    protected StateVariable findRelatedStateVariable(String str, String str2, String str3) throws LocalServiceBindingException {
        str = (str == null || str.length() <= 0) ? null : getStateVariable(str);
        if (str == null && str2 != null && str2.length() > 0) {
            str = AnnotationLocalServiceBinder.toUpnpStateVariableName(str2);
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Finding related state variable with argument name (converted to UPnP name): ");
            stringBuilder.append(str);
            logger.finer(stringBuilder.toString());
            str = getStateVariable(str2);
        }
        if (str == null && str2 != null && str2.length() > 0) {
            str = AnnotationLocalServiceBinder.toUpnpStateVariableName(str2);
            str2 = new StringBuilder();
            str2.append(Constants.ARG_TYPE_PREFIX);
            str2.append(str);
            str = str2.toString();
            str2 = log;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Finding related state variable with prefixed argument name (converted to UPnP name): ");
            stringBuilder2.append(str);
            str2.finer(stringBuilder2.toString());
            str = getStateVariable(str);
        }
        if (str != null || str3 == null || str3.length() <= null) {
            return str;
        }
        str2 = Reflections.getMethodPropertyName(str3);
        if (str2 == null) {
            return str;
        }
        str = log;
        str3 = new StringBuilder();
        str3.append("Finding related state variable with method property name: ");
        str3.append(str2);
        str.finer(str3.toString());
        return getStateVariable(AnnotationLocalServiceBinder.toUpnpStateVariableName(str2));
    }

    protected void validateType(StateVariable stateVariable, Class cls) throws LocalServiceBindingException {
        Default defaultR;
        if (ModelUtil.isStringConvertibleType(getStringConvertibleTypes(), cls)) {
            defaultR = Default.STRING;
        } else {
            defaultR = Default.getByJavaType(cls);
        }
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Expecting '");
        stringBuilder.append(stateVariable);
        stringBuilder.append("' to match default mapping: ");
        stringBuilder.append(defaultR);
        logger.finer(stringBuilder.toString());
        String str = "State variable '";
        if (defaultR != null) {
            if (!stateVariable.getTypeDetails().getDatatype().isHandlingJavaType(defaultR.getJavaType())) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(stateVariable);
                stringBuilder.append("' datatype can't handle action ");
                stringBuilder.append("argument's Java type (change one): ");
                stringBuilder.append(defaultR.getJavaType());
                throw new LocalServiceBindingException(stringBuilder.toString());
            }
        }
        if (defaultR == null) {
            if (stateVariable.getTypeDetails().getDatatype().getBuiltin() != null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(stateVariable);
                stringBuilder.append("' should be custom datatype ");
                stringBuilder.append("(action argument type is unknown Java type): ");
                stringBuilder.append(cls.getSimpleName());
                throw new LocalServiceBindingException(stringBuilder.toString());
            }
        }
        log.finer("State variable matches required argument datatype (or can't be validated because it is custom)");
    }

    protected StateVariable getStateVariable(String str) {
        for (StateVariable stateVariable : getStateVariables().keySet()) {
            if (stateVariable.getName().equals(str)) {
                return stateVariable;
            }
        }
        return null;
    }
}
