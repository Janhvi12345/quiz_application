package model.entity;

public class Admin {
private Integer aId;

private String password;

public Admin() {
	
}

public Admin(Integer aId, String password) {
	super();
	this.aId = aId;
	this.password = password;
}

public Integer getaId() {
	return aId;
}

public void setaId(Integer aId) {
	this.aId = aId;
}

public String getPassword() {
	return password;
}

public void setPassword(String password) {
	this.password = password;
}

@Override
public String toString() {
	return "Admin [aId=" + aId + ", password=" + password + "]";
}


}
