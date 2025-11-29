package org.fourthline.cling.model.meta;

import com.slzhibo.library.utils.LogConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import org.fourthline.cling.model.ServiceReference;
import org.fourthline.cling.model.ValidationError;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.model.types.Datatype.Builtin;
import org.fourthline.cling.model.types.ServiceId;
import org.fourthline.cling.model.types.ServiceType;

public abstract class Service<D extends Device, S extends Service> {
    private static final Logger log = Logger.getLogger(Service.class.getName());
    private final Map<String, Action> actions;
    private D device;
    private final ServiceId serviceId;
    private final ServiceType serviceType;
    private final Map<String, StateVariable> stateVariables;

    public abstract Action getQueryStateVariableAction();

    public Service(ServiceType serviceType, ServiceId serviceId) throws ValidationException {
        this(serviceType, serviceId, null, null);
    }

    public Service(ServiceType serviceType, ServiceId serviceId, Action<S>[] actionArr, StateVariable<S>[] stateVariableArr) throws ValidationException {
        this.actions = new HashMap();
        this.stateVariables = new HashMap();
        this.serviceType = serviceType;
        this.serviceId = serviceId;
        if (actionArr != null) {
            for (Action action : actionArr) {
                this.actions.put(action.getName(), action);
                action.setService(this);
            }
        }
        if (stateVariableArr != null) {
            for (Action<S>[] actionArr2 : stateVariableArr) {
                this.stateVariables.put(actionArr2.getName(), actionArr2);
                actionArr2.setService(this);
            }
        }
    }

    public ServiceType getServiceType() {
        return this.serviceType;
    }

    public ServiceId getServiceId() {
        return this.serviceId;
    }

    public boolean hasActions() {
        return getActions() != null && getActions().length > 0;
    }

    public Action<S>[] getActions() {
        Map map = this.actions;
        return map == null ? null : (Action[]) map.values().toArray(new Action[this.actions.values().size()]);
    }

    public boolean hasStateVariables() {
        return getStateVariables() != null && getStateVariables().length > 0;
    }

    public StateVariable<S>[] getStateVariables() {
        Map map = this.stateVariables;
        return map == null ? null : (StateVariable[]) map.values().toArray(new StateVariable[this.stateVariables.values().size()]);
    }

    public D getDevice() {
        return this.device;
    }

    void setDevice(D d) {
        if (this.device == null) {
            this.device = d;
            return;
        }
        throw new IllegalStateException("Final value has been set already, model is immutable");
    }

    public Action<S> getAction(String str) {
        Map map = this.actions;
        return map == null ? null : (Action) map.get(str);
    }

    public StateVariable<S> getStateVariable(String str) {
        String str2 = QueryStateVariableAction.VIRTUAL_STATEVARIABLE_INPUT;
        if (str2.equals(str)) {
            return new StateVariable(str2, new StateVariableTypeDetails(Builtin.STRING.getDatatype()));
        }
        str2 = QueryStateVariableAction.VIRTUAL_STATEVARIABLE_OUTPUT;
        if (str2.equals(str)) {
            return new StateVariable(str2, new StateVariableTypeDetails(Builtin.STRING.getDatatype()));
        }
        Map map = this.stateVariables;
        return map == null ? null : (StateVariable) map.get(str);
    }

    public StateVariable<S> getRelatedStateVariable(ActionArgument actionArgument) {
        return getStateVariable(actionArgument.getRelatedStateVariableName());
    }

    public Datatype<S> getDatatype(ActionArgument actionArgument) {
        return getRelatedStateVariable(actionArgument).getTypeDetails().getDatatype();
    }

    public ServiceReference getReference() {
        return new ServiceReference(getDevice().getIdentity().getUdn(), getServiceId());
    }

    public List<ValidationError> validate() {
        List<ValidationError> arrayList = new ArrayList();
        if (getServiceType() == null) {
            arrayList.add(new ValidationError(getClass(), LogConstants.SERVICE_TYPE, "Service type/info is required"));
        }
        if (getServiceId() == null) {
            arrayList.add(new ValidationError(getClass(), "serviceId", "Service ID is required"));
        }
        if (hasStateVariables()) {
            for (StateVariable validate : getStateVariables()) {
                arrayList.addAll(validate.validate());
            }
        }
        if (hasActions()) {
            for (Action action : getActions()) {
                List<ValidationError> validate2 = action.validate();
                if (validate2.size() > 0) {
                    this.actions.remove(action.getName());
                    Logger logger = log;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Discarding invalid action of service '");
                    stringBuilder.append(getServiceId());
                    String str = "': ";
                    stringBuilder.append(str);
                    stringBuilder.append(action.getName());
                    logger.warning(stringBuilder.toString());
                    for (ValidationError validationError : validate2) {
                        Logger logger2 = log;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Invalid action '");
                        stringBuilder2.append(action.getName());
                        stringBuilder2.append(str);
                        stringBuilder2.append(validationError);
                        logger2.warning(stringBuilder2.toString());
                    }
                }
            }
        }
        return arrayList;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(getClass().getSimpleName());
        stringBuilder.append(") ServiceId: ");
        stringBuilder.append(getServiceId());
        return stringBuilder.toString();
    }
}
