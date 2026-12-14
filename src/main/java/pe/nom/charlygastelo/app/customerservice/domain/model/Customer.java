package pe.nom.charlygastelo.app.customerservice.domain.model;

public record Customer(
        String id,
        CustomerType customerType,
        DocumentType documentType,
        String documentNumber,
        ProfileType profileType,
        String name,
        String lastName,
        String email,
        String phone,
        boolean active
) {
    public Customer updateWith(Customer newData) {
        return new Customer(
                this.id,
                newData.customerType,
                newData.documentType,
                newData.documentNumber,
                newData.profileType,
                newData.name,
                newData.lastName,
                newData.email,
                newData.phone,
                newData.active
        );

    }
}