package org.fourthline.cling.model.meta;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import org.fourthline.cling.model.ModelUtil;
import org.fourthline.cling.model.Validatable;
import org.fourthline.cling.model.ValidationError;
import org.fourthline.cling.model.meta.ActionArgument.Direction;

public class Action<S extends Service> implements Validatable {
    private static final Logger log = Logger.getLogger(Action.class.getName());
    private final ActionArgument[] arguments;
    private final ActionArgument[] inputArguments;
    private final String name;
    private final ActionArgument[] outputArguments;
    private S service;

    public Action(String str, ActionArgument[] actionArgumentArr) {
        this.name = str;
        str = null;
        if (actionArgumentArr != null) {
            List arrayList = new ArrayList();
            List arrayList2 = new ArrayList();
            int length = actionArgumentArr.length;
            while (str < length) {
                ActionArgument actionArgument = actionArgumentArr[str];
                actionArgument.setAction(this);
                if (actionArgument.getDirection().equals(Direction.IN)) {
                    arrayList.add(actionArgument);
                }
                if (actionArgument.getDirection().equals(Direction.OUT)) {
                    arrayList2.add(actionArgument);
                }
                str++;
            }
            this.arguments = actionArgumentArr;
            this.inputArguments = (ActionArgument[]) arrayList.toArray(new ActionArgument[arrayList.size()]);
            this.outputArguments = (ActionArgument[]) arrayList2.toArray(new ActionArgument[arrayList2.size()]);
            return;
        }
        this.arguments = new ActionArgument[0];
        this.inputArguments = new ActionArgument[0];
        this.outputArguments = new ActionArgument[0];
    }

    public String getName() {
        return this.name;
    }

    public boolean hasArguments() {
        return getArguments() != null && getArguments().length > 0;
    }

    public ActionArgument[] getArguments() {
        return this.arguments;
    }

    public S getService() {
        return this.service;
    }

    void setService(S s) {
        if (this.service == null) {
            this.service = s;
            return;
        }
        throw new IllegalStateException("Final value has been set already, model is immutable");
    }

    public ActionArgument<S> getFirstInputArgument() {
        if (hasInputArguments()) {
            return getInputArguments()[0];
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("No input arguments: ");
        stringBuilder.append(this);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public ActionArgument<S> getFirstOutputArgument() {
        if (hasOutputArguments()) {
            return getOutputArguments()[0];
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("No output arguments: ");
        stringBuilder.append(this);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public ActionArgument<S>[] getInputArguments() {
        return this.inputArguments;
    }

    public ActionArgument<S> getInputArgument(String str) {
        for (ActionArgument<S> actionArgument : getInputArguments()) {
            if (actionArgument.isNameOrAlias(str)) {
                return actionArgument;
            }
        }
        return null;
    }

    public ActionArgument<S>[] getOutputArguments() {
        return this.outputArguments;
    }

    public ActionArgument<S> getOutputArgument(String str) {
        for (ActionArgument<S> actionArgument : getOutputArguments()) {
            if (actionArgument.getName().equals(str)) {
                return actionArgument;
            }
        }
        return null;
    }

    public boolean hasInputArguments() {
        return getInputArguments() != null && getInputArguments().length > 0;
    }

    public boolean hasOutputArguments() {
        return getOutputArguments() != null && getOutputArguments().length > 0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(getClass().getSimpleName());
        stringBuilder.append(", Arguments: ");
        stringBuilder.append(getArguments() != null ? Integer.valueOf(getArguments().length) : "NO ARGS");
        stringBuilder.append(") ");
        stringBuilder.append(getName());
        return stringBuilder.toString();
    }

    public List<ValidationError> validate() {
        int i;
        ActionArgument actionArgument;
        int i2;
        int i3;
        int i4;
        List<ValidationError> arrayList = new ArrayList();
        String str = "UPnP specification violation of: ";
        if (getName() != null) {
            if (getName().length() != 0) {
                if (!ModelUtil.isValidUDAName(getName())) {
                    Logger logger = log;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(getService().getDevice());
                    logger.warning(stringBuilder.toString());
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid action name: ");
                    stringBuilder.append(this);
                    logger.warning(stringBuilder.toString());
                }
                for (ActionArgument actionArgument2 : getArguments()) {
                    if (getService().getStateVariable(actionArgument2.getRelatedStateVariableName()) == null) {
                        Class cls = getClass();
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Action argument references an unknown state variable: ");
                        stringBuilder2.append(actionArgument2.getRelatedStateVariableName());
                        arrayList.add(new ValidationError(cls, "arguments", stringBuilder2.toString()));
                    }
                }
                actionArgument2 = null;
                i2 = 0;
                i3 = 0;
                for (ActionArgument actionArgument3 : getArguments()) {
                    if (!actionArgument3.isReturnValue()) {
                        if (actionArgument3.getDirection() != Direction.IN) {
                            Logger logger2 = log;
                            StringBuilder stringBuilder3 = new StringBuilder();
                            stringBuilder3.append("UPnP specification violation of :");
                            stringBuilder3.append(getService().getDevice());
                            logger2.warning(stringBuilder3.toString());
                            log.warning("Input argument can not have <retval/>");
                        } else {
                            if (actionArgument2 != null) {
                                Logger logger3 = log;
                                StringBuilder stringBuilder4 = new StringBuilder();
                                stringBuilder4.append(str);
                                stringBuilder4.append(getService().getDevice());
                                logger3.warning(stringBuilder4.toString());
                                logger3 = log;
                                stringBuilder4 = new StringBuilder();
                                stringBuilder4.append("Only one argument of action '");
                                stringBuilder4.append(getName());
                                stringBuilder4.append("' can be <retval/>");
                                logger3.warning(stringBuilder4.toString());
                            }
                            i3 = i2;
                            actionArgument2 = actionArgument3;
                        }
                    }
                    i2++;
                }
                if (actionArgument2 != null) {
                    for (i4 = 0; i4 < i3; i4++) {
                        if (getArguments()[i4].getDirection() == Direction.OUT) {
                            Logger logger4 = log;
                            StringBuilder stringBuilder5 = new StringBuilder();
                            stringBuilder5.append(str);
                            stringBuilder5.append(getService().getDevice());
                            logger4.warning(stringBuilder5.toString());
                            logger4 = log;
                            stringBuilder5 = new StringBuilder();
                            stringBuilder5.append("Argument '");
                            stringBuilder5.append(actionArgument2.getName());
                            stringBuilder5.append("' of action '");
                            stringBuilder5.append(getName());
                            stringBuilder5.append("' is <retval/> but not the first OUT argument");
                            logger4.warning(stringBuilder5.toString());
                        }
                    }
                }
                for (ActionArgument validate : this.arguments) {
                    arrayList.addAll(validate.validate());
                }
                return arrayList;
            }
        }
        Class cls2 = getClass();
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append("Action without name of: ");
        stringBuilder6.append(getService());
        arrayList.add(new ValidationError(cls2, "name", stringBuilder6.toString()));
        for (i = 0; i < r3; i++) {
            if (getService().getStateVariable(actionArgument2.getRelatedStateVariableName()) == null) {
                Class cls3 = getClass();
                StringBuilder stringBuilder22 = new StringBuilder();
                stringBuilder22.append("Action argument references an unknown state variable: ");
                stringBuilder22.append(actionArgument2.getRelatedStateVariableName());
                arrayList.add(new ValidationError(cls3, "arguments", stringBuilder22.toString()));
            }
        }
        actionArgument2 = null;
        i2 = 0;
        i3 = 0;
        for (i4 = 0; i4 < i; i4++) {
            if (!actionArgument3.isReturnValue()) {
                if (actionArgument3.getDirection() != Direction.IN) {
                    if (actionArgument2 != null) {
                        Logger logger32 = log;
                        StringBuilder stringBuilder42 = new StringBuilder();
                        stringBuilder42.append(str);
                        stringBuilder42.append(getService().getDevice());
                        logger32.warning(stringBuilder42.toString());
                        logger32 = log;
                        stringBuilder42 = new StringBuilder();
                        stringBuilder42.append("Only one argument of action '");
                        stringBuilder42.append(getName());
                        stringBuilder42.append("' can be <retval/>");
                        logger32.warning(stringBuilder42.toString());
                    }
                    i3 = i2;
                    actionArgument2 = actionArgument3;
                } else {
                    Logger logger22 = log;
                    StringBuilder stringBuilder32 = new StringBuilder();
                    stringBuilder32.append("UPnP specification violation of :");
                    stringBuilder32.append(getService().getDevice());
                    logger22.warning(stringBuilder32.toString());
                    log.warning("Input argument can not have <retval/>");
                }
            }
            i2++;
        }
        if (actionArgument2 != null) {
            for (i4 = 0; i4 < i3; i4++) {
                if (getArguments()[i4].getDirection() == Direction.OUT) {
                    Logger logger42 = log;
                    StringBuilder stringBuilder52 = new StringBuilder();
                    stringBuilder52.append(str);
                    stringBuilder52.append(getService().getDevice());
                    logger42.warning(stringBuilder52.toString());
                    logger42 = log;
                    stringBuilder52 = new StringBuilder();
                    stringBuilder52.append("Argument '");
                    stringBuilder52.append(actionArgument2.getName());
                    stringBuilder52.append("' of action '");
                    stringBuilder52.append(getName());
                    stringBuilder52.append("' is <retval/> but not the first OUT argument");
                    logger42.warning(stringBuilder52.toString());
                }
            }
        }
        while (r4 < r2) {
            arrayList.addAll(validate.validate());
        }
        return arrayList;
    }

    public Action<S> deepCopy() {
        ActionArgument[] actionArgumentArr = new ActionArgument[getArguments().length];
        for (int i = 0; i < getArguments().length; i++) {
            actionArgumentArr[i] = getArguments()[i].deepCopy();
        }
        return new Action(getName(), actionArgumentArr);
    }
}
