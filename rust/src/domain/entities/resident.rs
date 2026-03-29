pub(crate) struct Resident {
    id: String,
    cpf: String,
    address: String,
    phone: String,
    person_id: String,
}

impl Resident {
    pub(crate) fn new(
        id: String,
        cpf: String,
        address: String,
        phone: String,
        person_id: String,
    ) -> Self {
        Self {
            id,
            cpf,
            address,
            phone,
            person_id,
        }
    }
}
