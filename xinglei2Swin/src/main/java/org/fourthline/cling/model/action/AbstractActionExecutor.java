package org.fourthline.cling.model.action;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.Command;
import org.fourthline.cling.model.ServiceManager;
import org.fourthline.cling.model.meta.Action;
import org.fourthline.cling.model.meta.ActionArgument;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.state.StateVariableAccessor;
import org.fourthline.cling.model.types.ErrorCode;
import org.seamless.util.Exceptions;

public abstract class AbstractActionExecutor implements ActionExecutor {
    private static Logger log = Logger.getLogger(AbstractActionExecutor.class.getName());
    protected Map<ActionArgument<LocalService>, StateVariableAccessor> outputArgumentAccessors = new HashMap();

    protected abstract void execute(ActionInvocation<LocalService> actionInvocation, Object obj) throws Exception;

    protected AbstractActionExecutor() {
    }

    protected AbstractActionExecutor(Map<ActionArgument<LocalService>, StateVariableAccessor> map) {
        this.outputArgumentAccessors = map;
    }

    public Map<ActionArgument<LocalService>, StateVariableAccessor> getOutputArgumentAccessors() {
        return this.outputArgumentAccessors;
    }

    public void execute(final ActionInvocation<LocalService> actionInvocation) {
        Logger logger;
        StringBuilder stringBuilder;
        String str = "Exception root cause: ";
        Logger logger2 = log;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Invoking on local service: ");
        stringBuilder2.append(actionInvocation);
        logger2.fine(stringBuilder2.toString());
        LocalService localService = (LocalService) actionInvocation.getAction().getService();
        try {
            if (localService.getManager() != null) {
                localService.getManager().execute(new Command() {
                    public void execute(ServiceManager serviceManager) throws Exception {
                        AbstractActionExecutor.this.execute(actionInvocation, serviceManager.getImplementation());
                    }

                    public String toString() {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Action invocation: ");
                        stringBuilder.append(actionInvocation.getAction());
                        return stringBuilder.toString();
                    }
                });
                return;
            }
            throw new IllegalStateException("Service has no implementation factory, can't get service instance");
        } catch (Throwable e) {
            if (log.isLoggable(Level.FINE)) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("ActionException thrown by service, wrapping in invocation and returning: ");
                stringBuilder.append(e);
                logger.fine(stringBuilder.toString());
                log.log(Level.FINE, str, Exceptions.unwrap(e));
            }
            actionInvocation.setFailure(e);
        } catch (Throwable e2) {
            if (log.isLoggable(Level.FINE)) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("InterruptedException thrown by service, wrapping in invocation and returning: ");
                stringBuilder.append(e2);
                logger.fine(stringBuilder.toString());
                log.log(Level.FINE, str, Exceptions.unwrap(e2));
            }
            actionInvocation.setFailure(new ActionCancelledException(e2));
        } catch (Throwable e22) {
            Throwable unwrap = Exceptions.unwrap(e22);
            if (log.isLoggable(Level.FINE)) {
                Logger logger3 = log;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Execution has thrown, wrapping root cause in ActionException and returning: ");
                stringBuilder3.append(e22);
                logger3.fine(stringBuilder3.toString());
                log.log(Level.FINE, str, unwrap);
            }
            actionInvocation.setFailure(new ActionException(ErrorCode.ACTION_FAILED, unwrap.getMessage() != null ? unwrap.getMessage() : unwrap.toString(), unwrap));
        }
    }

    protected Object readOutputArgumentValues(Action<LocalService> action, Object obj) throws Exception {
        Object obj2 = new Object[action.getOutputArguments().length];
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Attempting to retrieve output argument values using accessor: ");
        stringBuilder.append(obj2.length);
        logger.fine(stringBuilder.toString());
        action = action.getOutputArguments();
        int length = action.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            Object obj3 = action[i];
            Logger logger2 = log;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Calling acccessor method for: ");
            stringBuilder2.append(obj3);
            logger2.finer(stringBuilder2.toString());
            StateVariableAccessor stateVariableAccessor = (StateVariableAccessor) getOutputArgumentAccessors().get(obj3);
            if (stateVariableAccessor != null) {
                Logger logger3 = log;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Calling accessor to read output argument value: ");
                stringBuilder2.append(stateVariableAccessor);
                logger3.fine(stringBuilder2.toString());
                int i3 = i2 + 1;
                obj2[i2] = stateVariableAccessor.read(obj);
                i++;
                i2 = i3;
            } else {
                obj = new StringBuilder();
                obj.append("No accessor bound for: ");
                obj.append(obj3);
                throw new IllegalStateException(obj.toString());
            }
        }
        if (obj2.length == 1) {
            return obj2[0];
        }
        if (obj2.length <= null) {
            obj2 = null;
        }
        return obj2;
    }

    protected void setOutputArgumentValue(ActionInvocation<LocalService> actionInvocation, ActionArgument<LocalService> actionArgument, Object obj) throws ActionException {
        LocalService localService = (LocalService) actionInvocation.getAction().getService();
        if (obj != null) {
            try {
                if (localService.isStringConvertibleType(obj)) {
                    log.fine("Result of invocation matches convertible type, setting toString() single output argument value");
                    actionInvocation.setOutput(new ActionArgumentValue(actionArgument, obj.toString()));
                    return;
                }
                log.fine("Result of invocation is Object, setting single output argument value");
                actionInvocation.setOutput(new ActionArgumentValue(actionArgument, obj));
                return;
            } catch (Throwable e) {
                ErrorCode errorCode = ErrorCode.ARGUMENT_VALUE_INVALID;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Wrong type or invalid value for '");
                stringBuilder.append(actionArgument.getName());
                stringBuilder.append("': ");
                stringBuilder.append(e.getMessage());
                throw new ActionException(errorCode, stringBuilder.toString(), e);
            }
        }
        log.fine("Result of invocation is null, not setting any output argument value(s)");
    }
}
