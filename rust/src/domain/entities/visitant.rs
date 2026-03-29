pub(crate) struct Visitant {
    id: String,
    rg: String,
    person_id: String,
}

impl Visitant {
    pub(crate) fn new(id: String, rg: String, person_id: String) -> Self {
        Self { id, rg, person_id }
    }
}
