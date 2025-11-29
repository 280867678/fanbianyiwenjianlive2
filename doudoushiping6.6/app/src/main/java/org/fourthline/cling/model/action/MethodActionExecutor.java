package org.fourthline.cling.model.action;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.logging.Logger;
import org.fourthline.cling.model.meta.ActionArgument;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.profile.RemoteClientInfo;
import org.fourthline.cling.model.state.StateVariableAccessor;
import org.fourthline.cling.model.types.ErrorCode;

/* loaded from: classes.dex */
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

    /* JADX WARN: Removed duplicated region for block: B:24:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d7  */
    @Override // org.fourthline.cling.model.action.AbstractActionExecutor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void execute(org.fourthline.cling.model.action.ActionInvocation<org.fourthline.cling.model.meta.LocalService> r6, java.lang.Object r7) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.action.MethodActionExecutor.execute(org.fourthline.cling.model.action.ActionInvocation, java.lang.Object):void");
    }

    protected boolean isUseOutputArgumentAccessors(ActionInvocation<LocalService> actionInvocation) {
        for (ActionArgument<LocalService> actionArgument : actionInvocation.getAction().getOutputArguments()) {
            if (getOutputArgumentAccessors().get(actionArgument) != null) {
                return true;
            }
        }
        return false;
    }

    protected Object[] createInputArgumentValues(ActionInvocation<LocalService> actionInvocation, Method method) throws ActionException {
        LocalService service = actionInvocation.getAction().getService();
        ArrayList arrayList = new ArrayList();
        ActionArgument<LocalService>[] inputArguments = actionInvocation.getAction().getInputArguments();
        int length = inputArguments.length;
        char c = 0;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            ActionArgument<LocalService> actionArgument = inputArguments[i];
            Class<?> cls = method.getParameterTypes()[i2];
            ActionArgumentValue<LocalService> input = actionInvocation.getInput(actionArgument);
            if (!cls.isPrimitive() || !(input == null || input.toString().length() == 0)) {
                if (input == null) {
                    i2++;
                    arrayList.add(i2, null);
                } else {
                    String actionArgumentValue = input.toString();
                    if (actionArgumentValue.length() <= 0 || !service.isStringConvertibleType((Class) cls) || cls.isEnum()) {
                        i2++;
                        arrayList.add(i2, input.getValue());
                    } else {
                        try {
                            Class<?>[] clsArr = new Class[1];
                            clsArr[c] = String.class;
                            Constructor<?> constructor = cls.getConstructor(clsArr);
                            Logger logger = log;
                            logger.finer("Creating new input argument value instance with String.class constructor of type: " + cls);
                            i2++;
                            arrayList.add(i2, constructor.newInstance(actionArgumentValue));
                        } catch (Exception e) {
                            Logger logger2 = log;
                            logger2.warning("Error preparing action method call: " + method);
                            Logger logger3 = log;
                            logger3.warning("Can't convert input argument string to desired type of '" + actionArgument.getName() + "': " + e);
                            ErrorCode errorCode = ErrorCode.ARGUMENT_VALUE_INVALID;
                            throw new ActionException(errorCode, "Can't convert input argument string to desired type of '" + actionArgument.getName() + "': " + e);
                        }
                    }
                }
                i++;
                c = 0;
            } else {
                ErrorCode errorCode2 = ErrorCode.ARGUMENT_VALUE_INVALID;
                throw new ActionException(errorCode2, "Primitive action method argument '" + actionArgument.getName() + "' requires input value, can't be null or empty string");
            }
        }
        if (method.getParameterTypes().length > 0 && RemoteClientInfo.class.isAssignableFrom(method.getParameterTypes()[method.getParameterTypes().length - 1])) {
            if (actionInvocation instanceof RemoteActionInvocation) {
                RemoteActionInvocation remoteActionInvocation = (RemoteActionInvocation) actionInvocation;
                if (remoteActionInvocation.getRemoteClientInfo() != null) {
                    Logger logger4 = log;
                    logger4.finer("Providing remote client info as last action method input argument: " + method);
                    arrayList.add(i2, remoteActionInvocation.getRemoteClientInfo());
                }
            }
            arrayList.add(i2, null);
        }
        return arrayList.toArray(new Object[arrayList.size()]);
    }
}
