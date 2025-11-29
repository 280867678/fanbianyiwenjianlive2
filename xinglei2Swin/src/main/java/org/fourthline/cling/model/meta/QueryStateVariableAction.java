package org.fourthline.cling.model.meta;

import java.util.Collections;
import java.util.List;
import org.fourthline.cling.model.ValidationError;
import org.fourthline.cling.model.meta.ActionArgument.Direction;

public class QueryStateVariableAction<S extends Service> extends Action<S> {
    public static final String ACTION_NAME = "QueryStateVariable";
    public static final String INPUT_ARG_VAR_NAME = "varName";
    public static final String OUTPUT_ARG_RETURN = "return";
    public static final String VIRTUAL_STATEVARIABLE_INPUT = "VirtualQueryActionInput";
    public static final String VIRTUAL_STATEVARIABLE_OUTPUT = "VirtualQueryActionOutput";

    public String getName() {
        return ACTION_NAME;
    }

    public QueryStateVariableAction() {
        this(null);
    }

    public QueryStateVariableAction(S s) {
        r0 = new ActionArgument[2];
        r0[0] = new ActionArgument(INPUT_ARG_VAR_NAME, VIRTUAL_STATEVARIABLE_INPUT, Direction.IN);
        r0[1] = new ActionArgument(OUTPUT_ARG_RETURN, VIRTUAL_STATEVARIABLE_OUTPUT, Direction.OUT);
        super(ACTION_NAME, r0);
        setService(s);
    }

    public List<ValidationError> validate() {
        return Collections.EMPTY_LIST;
    }
}
