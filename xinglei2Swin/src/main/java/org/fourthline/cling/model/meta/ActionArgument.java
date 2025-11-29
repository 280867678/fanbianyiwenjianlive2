package org.fourthline.cling.model.meta;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import org.fourthline.cling.model.ModelUtil;
import org.fourthline.cling.model.Validatable;
import org.fourthline.cling.model.ValidationError;
import org.fourthline.cling.model.types.Datatype;

public class ActionArgument<S extends Service> implements Validatable {
    private static final Logger log = Logger.getLogger(ActionArgument.class.getName());
    private Action<S> action;
    private final String[] aliases;
    private final Direction direction;
    private final String name;
    private final String relatedStateVariableName;
    private final boolean returnValue;

    public enum Direction {
        IN,
        OUT
    }

    public ActionArgument(String str, String str2, Direction direction) {
        this(str, new String[0], str2, direction, false);
    }

    public ActionArgument(String str, String[] strArr, String str2, Direction direction) {
        this(str, strArr, str2, direction, false);
    }

    public ActionArgument(String str, String str2, Direction direction, boolean z) {
        this(str, new String[0], str2, direction, z);
    }

    public ActionArgument(String str, String[] strArr, String str2, Direction direction, boolean z) {
        this.name = str;
        this.aliases = strArr;
        this.relatedStateVariableName = str2;
        this.direction = direction;
        this.returnValue = z;
    }

    public String getName() {
        return this.name;
    }

    public String[] getAliases() {
        return this.aliases;
    }

    public boolean isNameOrAlias(String str) {
        if (getName().equalsIgnoreCase(str)) {
            return true;
        }
        for (String equalsIgnoreCase : this.aliases) {
            if (equalsIgnoreCase.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public String getRelatedStateVariableName() {
        return this.relatedStateVariableName;
    }

    public Direction getDirection() {
        return this.direction;
    }

    public boolean isReturnValue() {
        return this.returnValue;
    }

    public Action<S> getAction() {
        return this.action;
    }

    void setAction(Action<S> action) {
        if (this.action == null) {
            this.action = action;
            return;
        }
        throw new IllegalStateException("Final value has been set already, model is immutable");
    }

    public Datatype getDatatype() {
        return getAction().getService().getDatatype(this);
    }

    public List<ValidationError> validate() {
        String str;
        StringBuilder stringBuilder;
        StringBuilder stringBuilder2;
        Class cls = ActionArgument.class;
        List<ValidationError> arrayList = new ArrayList();
        if (getName() != null) {
            if (getName().length() != 0) {
                str = "UPnP specification violation of: ";
                Logger logger;
                if (!ModelUtil.isValidUDAName(getName())) {
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(getAction().getService().getDevice());
                    logger.warning(stringBuilder.toString());
                    logger = log;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Invalid argument name: ");
                    stringBuilder2.append(this);
                    logger.warning(stringBuilder2.toString());
                } else if (getName().length() > 32) {
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(getAction().getService().getDevice());
                    logger.warning(stringBuilder.toString());
                    logger = log;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Argument name should be less than 32 characters: ");
                    stringBuilder2.append(this);
                    logger.warning(stringBuilder2.toString());
                }
                str = "direction";
                if (getDirection() == null) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Argument '");
                    stringBuilder.append(getName());
                    stringBuilder.append("' requires a direction, either IN or OUT");
                    arrayList.add(new ValidationError(cls, str, stringBuilder.toString()));
                }
                if (isReturnValue() && getDirection() != Direction.OUT) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Return value argument '");
                    stringBuilder.append(getName());
                    stringBuilder.append("' must be direction OUT");
                    arrayList.add(new ValidationError(cls, str, stringBuilder.toString()));
                }
                return arrayList;
            }
        }
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Argument without name of: ");
        stringBuilder2.append(getAction());
        arrayList.add(new ValidationError(cls, "name", stringBuilder2.toString()));
        str = "direction";
        if (getDirection() == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Argument '");
            stringBuilder.append(getName());
            stringBuilder.append("' requires a direction, either IN or OUT");
            arrayList.add(new ValidationError(cls, str, stringBuilder.toString()));
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Return value argument '");
        stringBuilder.append(getName());
        stringBuilder.append("' must be direction OUT");
        arrayList.add(new ValidationError(cls, str, stringBuilder.toString()));
        return arrayList;
    }

    public ActionArgument<S> deepCopy() {
        return new ActionArgument(getName(), getAliases(), getRelatedStateVariableName(), getDirection(), isReturnValue());
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(ActionArgument.class.getSimpleName());
        stringBuilder.append(", ");
        stringBuilder.append(getDirection());
        stringBuilder.append(") ");
        stringBuilder.append(getName());
        return stringBuilder.toString();
    }
}
