package org.fourthline.cling.model.action;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import org.fourthline.cling.model.VariableValue;
import org.fourthline.cling.model.meta.ActionArgument;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.profile.RemoteClientInfo;
import org.fourthline.cling.model.state.StateVariableAccessor;
import org.fourthline.cling.model.types.ErrorCode;
import org.seamless.util.Reflections;

public class MethodActionExecutor extends AbstractActionExecutor {
    private static Logger log = Logger.getLogger(MethodActionExecutor.class.getName());
    protected Method method;

    public MethodActionExecutor(Method method) {
        this.method = method;
    }

    public MethodActionExecutor(Map<ActionArgument<LocalService>, StateVariableAccessor> map, Method method) {
        super(map);
        this.method = method;
    }

    public Method getMethod() {
        return this.method;
    }

    protected void execute(ActionInvocation<LocalService> actionInvocation, Object obj) throws Exception {
        Object[] createInputArgumentValues = createInputArgumentValues(actionInvocation, this.method);
        if (actionInvocation.getAction().hasOutputArguments()) {
            Object invoke;
            ActionArgument[] outputArguments;
            ErrorCode errorCode;
            StringBuilder stringBuilder;
            boolean equals = this.method.getReturnType().equals(Void.TYPE);
            Logger logger = log;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Calling local service method with output arguments: ");
            stringBuilder2.append(this.method);
            logger.fine(stringBuilder2.toString());
            int i = 0;
            if (equals) {
                log.fine("Action method is void, calling declared accessors(s) on service instance to retrieve ouput argument(s)");
                Reflections.invoke(this.method, obj, createInputArgumentValues);
                obj = readOutputArgumentValues(actionInvocation.getAction(), obj);
            } else if (isUseOutputArgumentAccessors(actionInvocation)) {
                log.fine("Action method is not void, calling declared accessor(s) on returned instance to retrieve ouput argument(s)");
                obj = readOutputArgumentValues(actionInvocation.getAction(), Reflections.invoke(this.method, obj, createInputArgumentValues));
            } else {
                log.fine("Action method is not void, using returned value as (single) output argument");
                invoke = Reflections.invoke(this.method, obj, createInputArgumentValues);
                obj = null;
                outputArguments = actionInvocation.getAction().getOutputArguments();
                if (obj == null && (invoke instanceof Object[]) != null) {
                    createInputArgumentValues = (Object[]) invoke;
                    obj = log;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Accessors returned Object[], setting output argument values: ");
                    stringBuilder2.append(createInputArgumentValues.length);
                    obj.fine(stringBuilder2.toString());
                    while (i < outputArguments.length) {
                        setOutputArgumentValue(actionInvocation, outputArguments[i], createInputArgumentValues[i]);
                        i++;
                    }
                } else if (outputArguments.length != 1) {
                    setOutputArgumentValue(actionInvocation, outputArguments[0], invoke);
                } else {
                    errorCode = ErrorCode.ACTION_FAILED;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Method return does not match required number of output arguments: ");
                    stringBuilder.append(outputArguments.length);
                    throw new ActionException(errorCode, stringBuilder.toString());
                }
                return;
            }
            invoke = obj;
            obj = true;
            outputArguments = actionInvocation.getAction().getOutputArguments();
            if (obj == null) {
            }
            if (outputArguments.length != 1) {
                errorCode = ErrorCode.ACTION_FAILED;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Method return does not match required number of output arguments: ");
                stringBuilder.append(outputArguments.length);
                throw new ActionException(errorCode, stringBuilder.toString());
            }
            setOutputArgumentValue(actionInvocation, outputArguments[0], invoke);
            return;
        }
        actionInvocation = log;
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Calling local service method with no output arguments: ");
        stringBuilder3.append(this.method);
        actionInvocation.fine(stringBuilder3.toString());
        Reflections.invoke(this.method, obj, createInputArgumentValues);
    }

    protected boolean isUseOutputArgumentAccessors(ActionInvocation<LocalService> actionInvocation) {
        for (Object obj : actionInvocation.getAction().getOutputArguments()) {
            if (getOutputArgumentAccessors().get(obj) != null) {
                return true;
            }
        }
        return false;
    }

    protected Object[] createInputArgumentValues(ActionInvocation<LocalService> actionInvocation, Method method) throws ActionException {
        ActionInvocation<LocalService> actionInvocation2 = actionInvocation;
        Method method2 = method;
        LocalService localService = (LocalService) actionInvocation.getAction().getService();
        List arrayList = new ArrayList();
        ActionArgument[] inputArguments = actionInvocation.getAction().getInputArguments();
        int length = inputArguments.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            ActionArgument actionArgument = inputArguments[i2];
            Class cls = method.getParameterTypes()[i3];
            VariableValue input = actionInvocation2.getInput(actionArgument);
            if (cls.isPrimitive()) {
                if (input == null || input.toString().length() == 0) {
                    ErrorCode errorCode = ErrorCode.ARGUMENT_VALUE_INVALID;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Primitive action method argument '");
                    stringBuilder.append(actionArgument.getName());
                    stringBuilder.append("' requires input value, can't be null or empty string");
                    throw new ActionException(errorCode, stringBuilder.toString());
                }
            }
            if (input == null) {
                int i4 = i3 + 1;
                arrayList.add(i3, null);
                i3 = i4;
            } else {
                if (input.toString().length() <= 0 || !localService.isStringConvertibleType(cls) || cls.isEnum()) {
                    i = i3 + 1;
                    arrayList.add(i3, input.getValue());
                    i3 = i;
                } else {
                    try {
                        Constructor constructor = cls.getConstructor(new Class[]{String.class});
                        Logger logger = log;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Creating new input argument value instance with String.class constructor of type: ");
                        stringBuilder2.append(cls);
                        logger.finer(stringBuilder2.toString());
                        Object[] objArr = new Object[]{r9};
                        int i5 = i3 + 1;
                        arrayList.add(i3, constructor.newInstance(objArr));
                        i3 = i5;
                    } catch (Exception e) {
                        Logger logger2 = log;
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("Error preparing action method call: ");
                        stringBuilder3.append(method2);
                        logger2.warning(stringBuilder3.toString());
                        Logger logger3 = log;
                        stringBuilder = new StringBuilder();
                        String str = "Can't convert input argument string to desired type of '";
                        stringBuilder.append(str);
                        stringBuilder.append(actionArgument.getName());
                        String str2 = "': ";
                        stringBuilder.append(str2);
                        stringBuilder.append(e);
                        logger3.warning(stringBuilder.toString());
                        ErrorCode errorCode2 = ErrorCode.ARGUMENT_VALUE_INVALID;
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append(str);
                        stringBuilder4.append(actionArgument.getName());
                        stringBuilder4.append(str2);
                        stringBuilder4.append(e);
                        throw new ActionException(errorCode2, stringBuilder4.toString());
                    }
                }
            }
            i2++;
            i = 0;
        }
        if (method.getParameterTypes().length > 0 && RemoteClientInfo.class.isAssignableFrom(method.getParameterTypes()[method.getParameterTypes().length - 1])) {
            if (actionInvocation2 instanceof RemoteActionInvocation) {
                RemoteActionInvocation remoteActionInvocation = (RemoteActionInvocation) actionInvocation2;
                if (remoteActionInvocation.getRemoteClientInfo() != null) {
                    logger2 = log;
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("Providing remote client info as last action method input argument: ");
                    stringBuilder5.append(method2);
                    logger2.finer(stringBuilder5.toString());
                    arrayList.add(i3, remoteActionInvocation.getRemoteClientInfo());
                }
            }
            arrayList.add(i3, null);
        }
        return arrayList.toArray(new Object[arrayList.size()]);
    }
}
